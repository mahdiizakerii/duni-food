package com.example.dunifood.data.repository

import com.example.dunifood.data.model.Food

class FoodRepository {
    private val foods = mutableListOf(
        Food(
            Name = "رستوران سنتی",
            Price = "250,000 تومان",
            City = "تهران",
            Distance = 2.5,
            rating = 4.5f,
            urlImage = "https://picsum.photos/300/200?random=1",
            numOfRating = 120
        ),
        Food(
            Name = "کافه ویونا",
            Price = "180,000 تومان",
            City = "کرج",
            Distance = 1.2,
            rating = 4.2f,
            urlImage = "https://picsum.photos/300/200?random=2",
            numOfRating = 85
        ),
        Food(
            Name = "فست فود برگرلند",
            Price = "320,000 تومان",
            City = "تهران",
            Distance = 3.8,
            rating = 4.8f,
            urlImage = "https://picsum.photos/300/200?random=3",
            numOfRating = 240
        ),
        Food(
            Name = "پیتزا ایتالیایی",
            Price = "290,000 تومان",
            City = "تبریز",
            Distance = 4.1,
            rating = 4.6f,
            urlImage = "https://picsum.photos/300/200?random=4",
            numOfRating = 156
        ),
        Food(
            Name = "کافه دنج",
            Price = "150,000 تومان",
            City = "اصفهان",
            Distance = 0.8,
            rating = 4.3f,
            urlImage = "https://picsum.photos/300/200?random=5",
            numOfRating = 67
        ),
        Food(
            Name = "رستوران دریایی",
            Price = "450,000 تومان",
            City = "رشت",
            Distance = 5.2,
            rating = 4.9f,
            urlImage = "https://picsum.photos/300/200?random=6",
            numOfRating = 310
        ),
        Food(
            Name = "برگر تایم",
            Price = "220,000 تومان",
            City = "شیراز",
            Distance = 2.0,
            rating = 4.1f,
            urlImage = "https://picsum.photos/300/200?random=7",
            numOfRating = 92
        ),
        Food(
            Name = "رستوران ایتالیایی",
            Price = "380,000 تومان",
            City = "تهران",
            Distance = 6.3,
            rating = 4.7f,
            urlImage = "https://picsum.photos/300/200?random=8",
            numOfRating = 198
        ),
        Food(
            Name = "کافه کلاسیک",
            Price = "120,000 تومان",
            City = "یزد",
            Distance = 1.5,
            rating = 3.9f,
            urlImage = "https://picsum.photos/300/200?random=9",
            numOfRating = 43
        ),
        Food(
            Name = "فودکورت مرکزی",
            Price = "200,000 تومان",
            City = "مشهد",
            Distance = 3.0,
            rating = 4.4f,
            urlImage = "https://picsum.photos/300/200?random=10",
            numOfRating = 134
        )
    )
    fun getFoods(): List<Food> = foods.toList()

    fun addFood(food: Food) {
        foods.add(0, food)
    }

    fun removeFood(position: Int) {
        if (position in foods.indices) {
            foods.removeAt(position)
        }
    }

    fun generateRandomFood(
        name: String,
        price: String,
        city: String,
        distance: Double
    ): Food {

        val randomFood = foods.random()

        return Food(
            Name = name,
            Price = price,
            City = city,
            Distance = distance,
            rating = (1..5).random().toFloat(),
            urlImage = randomFood.urlImage,
            numOfRating = (1..150).random()
        )
    }

    fun updateFood(newFood: Food, position: Int) {
        if (position in foods.indices) {
            foods[position] = newFood
        }
    }

    fun searchFoods(query: String): List<Food> {
        return foods.filter {
            it.Name.contains(query, ignoreCase = true) ||
                    it.City.contains(query, ignoreCase = true)
        }
    }
}