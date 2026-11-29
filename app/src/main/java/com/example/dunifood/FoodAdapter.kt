package com.example.dunifood

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import jp.wasabeef.glide.transformations.RoundedCornersTransformation


class FoodAdapter (private val data: ArrayList<Food>, private val context: Context): RecyclerView.Adapter<FoodAdapter.FoodViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): FoodViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.itemfood, parent , false)
        return FoodViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: FoodViewHolder,
        position: Int
    ) {
        holder.bindData(position)
    }

    override fun getItemCount(): Int {
        return data.size
    }

    inner class FoodViewHolder(itemView :View,) :RecyclerView.ViewHolder(itemView){
        val imgMain = itemView.findViewById<ImageView>(R.id.imgMain)
        val txtName = itemView.findViewById<TextView>(R.id.txtFoodName)
        val txtCity = itemView.findViewById<TextView>(R.id.txtFoodCity)
        val txtPrice = itemView.findViewById<TextView>(R.id.txtFoodPrice)
        val rating = itemView.findViewById<RatingBar>(R.id.rating)
        val txtDistance = itemView.findViewById<TextView>(R.id.txtFoodDistance)

        fun bindData (position: Int){
            txtName.text = data[position].txtName
            txtCity.text = data[position].txtCity
            txtPrice.text = data[position].txtPrice
            txtDistance.text = data[position].txtDistance.toString()
            rating.rating = data[position].rating

            Glide
                .with(context)
                .load(data[position].urlImage)
                .transform(RoundedCornersTransformation(16 ,4))
                .into(imgMain)
        }

    }
    fun addFood(newFood :Food) {
        data.add(0,newFood)
        notifyItemInserted(0)
    }
}