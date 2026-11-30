package com.example.dunifood.data.ui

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
    private val onFoodClick: (Food, Int) -> Unit
) : RecyclerView.Adapter<FoodAdapter.FoodViewHolder>() {

    inner class FoodViewHolder(
        private val binding: ItemfoodBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(food: Food) {
            binding.txtFoodName.text = food.Name
            binding.txtFoodCity.text = food.City
            binding.txtFoodPrice.text = food.Price
            binding.txtFoodDistance.text = food.Distance.toString()

            Glide.with(binding.root)
                .load(food.urlImage)
                .transform(RoundedCornersTransformation(16, 4))
                .into(binding.imgMain)

            binding.root.setOnLongClickListener {
                val position = adapterPosition

                if (position != RecyclerView.NO_POSITION) {
                    onFoodLongClick(foods.getFoods()[position], position)
                }

                true
            }

            binding.root.setOnClickListener {
                val position = adapterPosition

                if (position != RecyclerView.NO_POSITION) {
                    onFoodClick(foods.getFoods()[position], position)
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

    override fun onBindViewHolder(
        holder: FoodViewHolder,
        position: Int
    ) {
        holder.bind(foods.getFoods()[position])
    }

    override fun getItemCount() = foods.getFoods().size

    fun addFood(food: Food) {
        foods.addFood(food)
        notifyItemInserted(0)
    }

    fun removeFood(position: Int) {
        foods.removeFood(position)
        notifyItemRemoved(position)
    }

    fun updateFood(newFood: Food , pos :Int) {
        foods.updateFood(newFood , pos)
        notifyItemChanged(pos)
    }

}
