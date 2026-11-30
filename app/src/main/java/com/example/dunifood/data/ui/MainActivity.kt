package com.example.dunifood.data.ui

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.dunifood.R
import com.example.dunifood.data.model.Food
import com.example.dunifood.data.repository.FoodRepository
import com.example.dunifood.databinding.ActivityMainBinding
import com.example.dunifood.databinding.DeleteItemBinding
import com.example.dunifood.databinding.UpdateItemBinding

@Suppress("UNCHECKED_CAST")
class MainActivity : AppCompatActivity() {
    lateinit var binding : ActivityMainBinding
    lateinit var myAdapter: FoodAdapter
    private val foodRepository = FoodRepository()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        myAdapter = FoodAdapter(
            foodRepository,
            onFoodClick = { food, position ->
                showUpdateDialog(food, position)
            },
            onFoodLongClick = { food, position ->
                showDeleteDialog(food, position)
            }
        )
        binding.recyclerMain.adapter = myAdapter
        binding.recyclerMain.layoutManager = LinearLayoutManager(this, RecyclerView.VERTICAL, false)
        binding.edtSearch.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(p0: Editable?) {}

            override fun beforeTextChanged(
                s: CharSequence?, start: Int, count: Int, after: Int
            ) {}

            override fun onTextChanged(
                s: CharSequence?, start: Int, before: Int, count: Int
            ) {
                val result = foodRepository.searchFoods(s.toString())
                myAdapter.filterFoods(result)
            }
        })
        binding.fabAdd.setOnClickListener {

            val dialog = AlertDialog.Builder(this)
            val dialogView = layoutInflater.inflate(R.layout.add_new_item, null)
            dialog.setView(dialogView)
            dialog.setCancelable(true)
            dialog.create()
            dialog.show()

            dialogView.findViewById<Button>(R.id.btnUpdate).setOnClickListener {

                if(
                    dialogView.findViewById<EditText>(R.id.dialog_edtNameFood).length() > 0 &&
                    dialogView.findViewById<EditText>(R.id.dialog_edtCityFood).length()  > 0 &&
                    dialogView.findViewById<EditText>(R.id.dialog_edtDistance).length()  > 0 &&
                    dialogView.findViewById<EditText>(R.id.dialog_edtPriceFood).length()  > 0
                ) {
                    val txtName = dialogView.findViewById<EditText>(R.id.dialog_edtNameFood).text.toString()
                    val txtPrice = dialogView.findViewById<EditText>(R.id.dialog_edtPriceFood).text.toString()
                    val txtCity = dialogView.findViewById<EditText>(R.id.dialog_edtCityFood).text.toString()

                    val distance = dialogView.findViewById<EditText>(R.id.dialog_edtDistance)
                        .text.toString().toDoubleOrNull()

                    val newFood = foodRepository.generateRandomFood(
                        name = txtName,
                        price = txtPrice,
                        city = txtCity,
                        distance = distance!!
                    )
                    myAdapter.addFood(newFood)
                }else {
                    Toast.makeText(this, "لطفا همه مقادیر را وارد کنید", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun showDeleteDialog(food: Food, position: Int) {
        val dialog = AlertDialog.Builder(this).create()
        val dialogBinding = DeleteItemBinding.inflate(layoutInflater)

        dialog.setView(dialogBinding.root)
        dialog.show()

        dialogBinding.btnCancel.setOnClickListener {
            dialog.dismiss()
        }

        dialogBinding.btnDone.setOnClickListener {
            myAdapter.removeFood(position)
            dialog.dismiss()
        }
    }

    private fun showUpdateDialog(food: Food, position: Int) {

        val dialog = AlertDialog.Builder(this).create()
        val dialogBinding = UpdateItemBinding.inflate(layoutInflater)

        dialog.setView(dialogBinding.root)

        dialogBinding.dialogEdtNameFood.setText(food.Name)
        dialogBinding.dialogEdtCityFood.setText(food.City)
        dialogBinding.dialogEdtPriceFood.setText(food.Price)
        dialogBinding.dialogEdtDistance.setText(food.Distance.toString())

        dialog.show()

        dialogBinding.btnUpdate.setOnClickListener {

            val name = dialogBinding.dialogEdtNameFood.text.toString()
            val city = dialogBinding.dialogEdtCityFood.text.toString()
            val price = dialogBinding.dialogEdtPriceFood.text.toString()
            val distance = dialogBinding.dialogEdtDistance.text.toString().toDoubleOrNull()

            if (name.isBlank() || city.isBlank() || price.isBlank() || distance == null) {
                Toast.makeText(
                    this,
                    "لطفا مقادیر معتبر وارد کنید",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val updatedFood = food.copy(
                Name = name,
                City = city,
                Price = price,
                Distance = distance
            )

            myAdapter.updateFood(updatedFood, position)

            dialog.dismiss()
        }
    }


}