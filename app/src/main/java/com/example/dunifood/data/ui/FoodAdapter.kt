package com.example.dunifood.data.ui

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.dunifood.data.model.Food
import com.example.dunifood.data.repository.FoodRepository
import com.example.dunifood.databinding.ItemfoodBinding
import jp.wasabeef.glide.transformations.RoundedCornersTransformation

class FoodAdapter(
    private val foods: FoodRepository,
    private val onFoodLongClick: (Food, Int) -> Unit,
    private val onFoodClick: (Food, Int) -> Unit,
    private var foodList: List<Food> = foods.getFoods()
) : RecyclerView.Adapter<FoodAdapter.FoodViewHolder>() {

    inner class FoodViewHolder(
        private val binding: ItemfoodBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(food: Food) {
            binding.txtFoodName.text = food.Name
            binding.txtFoodCity.text = food.City
            binding.txtFoodPrice.text = food.Price
            binding.txtFoodDistance.text = "${food.Distance} miles away"
            binding.ratingBar.rating = food.rating
            binding.rating.text = "${food.rating} (${food.numOfRating})"

            Glide.with(binding.root)
                .load(food.urlImage)
                .transform(RoundedCornersTransformation(16, 0))
                .into(binding.imgMain)

            binding.root.setOnLongClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION && position in foodList.indices) {
                    onFoodLongClick(foodList[position], position)
                }
                true
            }

            binding.root.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION && position in foodList.indices) {
                    onFoodClick(foodList[position], position)
                }
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): FoodViewHolder {
        val binding = ItemfoodBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return FoodViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FoodViewHolder, position: Int) {
        holder.bind(foodList[position])
    }

    override fun getItemCount() = foodList.size

    fun addFood(food: Food) {
        foods.addFood(food)
        foodList = foods.getFoods()
        notifyItemInserted(0)
    }

    fun removeFood(position: Int) {
        foods.removeFood(position)
        foodList = foods.getFoods()
        notifyItemRemoved(position)
    }

    fun updateFood(newFood: Food, pos: Int) {
        foods.updateFood(newFood, pos)
        foodList = foods.getFoods()
        notifyItemChanged(pos)
    }

    @SuppressLint("NotifyDataSetChanged")
    fun filterFoods(result: List<Food>) {
        foodList = result
        notifyDataSetChanged()
    }
}
