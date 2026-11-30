package com.example.dunifood.data.ui

import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.coordinatorlayout.widget.CoordinatorLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updateLayoutParams
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.dunifood.R
import com.example.dunifood.data.model.Food
import com.example.dunifood.data.repository.FoodRepository
import com.example.dunifood.databinding.ActivityMainBinding
import com.example.dunifood.databinding.DeleteItemBinding
import com.example.dunifood.databinding.UpdateItemBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var myAdapter: FoodAdapter
    private val foodRepository = FoodRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            binding.topBarContainer.setPadding(
                binding.topBarContainer.paddingLeft,
                systemBars.top + 16,
                binding.topBarContainer.paddingRight,
                16
            )

            binding.recyclerMain.setPadding(
                binding.recyclerMain.paddingLeft,
                binding.recyclerMain.paddingTop,
                binding.recyclerMain.paddingRight,
                systemBars.bottom + 90
            )

            binding.fabAdd.updateLayoutParams<CoordinatorLayout.LayoutParams> {
                bottomMargin = systemBars.bottom + 20
            }

            insets
        }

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
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val result = foodRepository.searchFoods(s.toString())
                myAdapter.filterFoods(result)
            }
        })

        binding.fabAdd.setOnClickListener {
            showAddFoodDialog()
        }
    }

    private fun showAddFoodDialog() {
        val dialogView = layoutInflater.inflate(R.layout.add_new_item, null)
        val dialog = MaterialAlertDialogBuilder(this)
            .setView(dialogView)
            .setCancelable(true)
            .create()

        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.show()

        val btnCancel = dialogView.findViewById<Button>(R.id.btnCancel)
        val btnAdd = dialogView.findViewById<Button>(R.id.btnUpdate)

        btnCancel.setOnClickListener {
            dialog.dismiss()
        }

        btnAdd.setOnClickListener {
            val edtName = dialogView.findViewById<EditText>(R.id.dialog_edtNameFood)
            val edtCity = dialogView.findViewById<EditText>(R.id.dialog_edtCityFood)
            val edtDistance = dialogView.findViewById<EditText>(R.id.dialog_edtDistance)
            val edtPrice = dialogView.findViewById<EditText>(R.id.dialog_edtPriceFood)

            val txtName = edtName.text.toString().trim()
            val txtCity = edtCity.text.toString().trim()
            val txtPrice = edtPrice.text.toString().trim()
            val distanceStr = edtDistance.text.toString().trim()

            if (txtName.isBlank() || txtCity.isBlank() || txtPrice.isBlank() || distanceStr.isBlank()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val distance = distanceStr.toDoubleOrNull()
            if (distance == null) {
                Toast.makeText(this, "Please enter a valid distance", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val newFood = foodRepository.generateRandomFood(
                name = txtName,
                price = txtPrice,
                city = txtCity,
                distance = distance
            )
            myAdapter.addFood(newFood)
            binding.recyclerMain.smoothScrollToPosition(0)
            dialog.dismiss()
            Toast.makeText(this, "Food added successfully", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showDeleteDialog(food: Food, position: Int) {
        val dialogBinding = DeleteItemBinding.inflate(layoutInflater)
        val dialog = MaterialAlertDialogBuilder(this)
            .setView(dialogBinding.root)
            .setCancelable(true)
            .create()

        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.show()

        dialogBinding.btnCancel.setOnClickListener {
            dialog.dismiss()
        }

        dialogBinding.btnDone.setOnClickListener {
            myAdapter.removeFood(position)
            dialog.dismiss()
            Toast.makeText(this, "Food item deleted", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showUpdateDialog(food: Food, position: Int) {
        val dialogBinding = UpdateItemBinding.inflate(layoutInflater)
        val dialog = MaterialAlertDialogBuilder(this)
            .setView(dialogBinding.root)
            .setCancelable(true)
            .create()

        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        dialogBinding.dialogEdtNameFood.setText(food.Name)
        dialogBinding.dialogEdtCityFood.setText(food.City)
        dialogBinding.dialogEdtPriceFood.setText(food.Price)
        dialogBinding.dialogEdtDistance.setText(food.Distance.toString())

        dialog.show()

        dialogBinding.btnCancel.setOnClickListener {
            dialog.dismiss()
        }

        dialogBinding.btnUpdate.setOnClickListener {
            val name = dialogBinding.dialogEdtNameFood.text.toString().trim()
            val city = dialogBinding.dialogEdtCityFood.text.toString().trim()
            val price = dialogBinding.dialogEdtPriceFood.text.toString().trim()
            val distanceStr = dialogBinding.dialogEdtDistance.text.toString().trim()
            val distance = distanceStr.toDoubleOrNull()

            if (name.isBlank() || city.isBlank() || price.isBlank() || distance == null) {
                Toast.makeText(this, "Please enter valid details", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val formattedPrice = if (price.startsWith("$")) price else "$$price"

            val updatedFood = food.copy(
                Name = name,
                City = city,
                Price = formattedPrice,
                Distance = distance
            )

            myAdapter.updateFood(updatedFood, position)
            dialog.dismiss()
            Toast.makeText(this, "Food item updated", Toast.LENGTH_SHORT).show()
        }
    }
}
