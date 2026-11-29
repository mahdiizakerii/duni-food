package com.example.dunifood

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.dunifood.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    lateinit var binding : ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val foodList = arrayListOf(
            Food(
                txtName = "رستوران سنتی",
                txtPrice = "250,000 تومان",
                txtCity = "تهران",
                txtDistance = "2.5 km",
                rating = 4.5f,
                urlImage = "https://picsum.photos/300/200?random=1",
                numOfRating = 120
            ),
            Food(
                txtName = "کافه ویونا",
                txtPrice = "180,000 تومان",
                txtCity = "کرج",
                txtDistance = "1.2 km",
                rating = 4.2f,
                urlImage = "https://picsum.photos/300/200?random=2",
                numOfRating = 85
            ),
            Food(
                txtName = "فست فود برگرلند",
                txtPrice = "320,000 تومان",
                txtCity = "تهران",
                txtDistance = "3.8 km",
                rating = 4.8f,
                urlImage = "https://picsum.photos/300/200?random=3",
                numOfRating = 240
            ),
            Food(
                txtName = "پیتزا ایتالیایی",
                txtPrice = "290,000 تومان",
                txtCity = "تبریز",
                txtDistance = "4.1 km",
                rating = 4.6f,
                urlImage = "https://picsum.photos/300/200?random=4",
                numOfRating = 156
            ),
            Food(
                txtName = "کافه دنج",
                txtPrice = "150,000 تومان",
                txtCity = "اصفهان",
                txtDistance = "0.8 km",
                rating = 4.3f,
                urlImage = "https://picsum.photos/300/200?random=5",
                numOfRating = 67
            ),
            Food(
                txtName = "رستوران دریایی",
                txtPrice = "450,000 تومان",
                txtCity = "رشت",
                txtDistance = "5.2 km",
                rating = 4.9f,
                urlImage = "https://picsum.photos/300/200?random=6",
                numOfRating = 310
            ),
            Food(
                txtName = "برگر تایم",
                txtPrice = "220,000 تومان",
                txtCity = "شیراز",
                txtDistance = "2.0 km",
                rating = 4.1f,
                urlImage = "https://picsum.photos/300/200?random=7",
                numOfRating = 92
            ),
            Food(
                txtName = "رستوران ایتالیایی",
                txtPrice = "380,000 تومان",
                txtCity = "تهران",
                txtDistance = "6.3 km",
                rating = 4.7f,
                urlImage = "https://picsum.photos/300/200?random=8",
                numOfRating = 198
            ),
            Food(
                txtName = "کافه کلاسیک",
                txtPrice = "120,000 تومان",
                txtCity = "یزد",
                txtDistance = "1.5 km",
                rating = 3.9f,
                urlImage = "https://picsum.photos/300/200?random=9",
                numOfRating = 43
            ),
            Food(
                txtName = "فودکورت مرکزی",
                txtPrice = "200,000 تومان",
                txtCity = "مشهد",
                txtDistance = "3.0 km",
                rating = 4.4f,
                urlImage = "https://picsum.photos/300/200?random=10",
                numOfRating = 134
            )
        )
        val myAdapter = FoodAdapter(foodList, parent)
        binding.recyclerMain.adapter = myAdapter
        binding.recyclerMain.layoutManager = LinearLayoutManager(this, RecyclerView.VERTICAL, false
        )
    }
}