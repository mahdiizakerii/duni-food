package com.example.dunifood.data.repository

import com.example.dunifood.data.model.Food

class FoodRepository {

    private val foods = mutableListOf(
        Food(
            Name = "Viola Cafe",
            Price = "$18.00",
            City = "Los Angeles",
            Distance = 1.2,
            rating = 4.2f,
            urlImage = "https://commons.wikimedia.org/wiki/Special:FilePath/Bacon_butty_sandwich_roll.JPG?width=500",
            numOfRating = 85
        ),
        Food(
            Name = "Burger Land",
            Price = "$15.50",
            City = "Chicago",
            Distance = 3.8,
            rating = 4.8f,
            urlImage = "https://commons.wikimedia.org/wiki/Special:FilePath/Burger_with_fried_onions_and_Frensh_fries.jpg?width=500",
            numOfRating = 240
        ),
        Food(
            Name = "Italian Pizza",
            Price = "$22.00",
            City = "Houston",
            Distance = 4.1,
            rating = 4.6f,
            urlImage = "https://commons.wikimedia.org/wiki/Special:FilePath/Pizza_in_a_restaurant.jpg?width=500",
            numOfRating = 156
        ),
        Food(
            Name = "Seafood Shack",
            Price = "$35.00",
            City = "San Francisco",
            Distance = 5.2,
            rating = 4.9f,
            urlImage = "https://commons.wikimedia.org/wiki/Special:FilePath/Ceviche_from_Peru.jpg?width=500",
            numOfRating = 310
        ),
        Food(
            Name = "Burger Time",
            Price = "$16.00",
            City = "Seattle",
            Distance = 2.0,
            rating = 4.1f,
            urlImage = "https://commons.wikimedia.org/wiki/Special:FilePath/Filipino_Beef_Burger.jpg?width=500",
            numOfRating = 92
        ),
        Food(
            Name = "Classic Pasta",
            Price = "$28.00",
            City = "Boston",
            Distance = 6.3,
            rating = 4.7f,
            urlImage = "https://commons.wikimedia.org/wiki/Special:FilePath/Pasta_Toscana.png?width=500",
            numOfRating = 198
        ),
        Food(
            Name = "Central Food Court",
            Price = "$20.00",
            City = "Miami",
            Distance = 3.0,
            rating = 4.4f,
            urlImage = "https://commons.wikimedia.org/wiki/Special:FilePath/A_combo_of_fast_foods.jpg?width=500",
            numOfRating = 134
        ),
        Food(
            Name = "Golden Pizza",
            Price = "$19.00",
            City = "Dallas",
            Distance = 2.7,
            rating = 4.6f,
            urlImage = "https://commons.wikimedia.org/wiki/Special:FilePath/Pizza_%2825569355408%29.jpg?width=500",
            numOfRating = 178
        ),
        Food(
            Name = "Royal Burger",
            Price = "$17.50",
            City = "Las Vegas",
            Distance = 3.2,
            rating = 4.7f,
            urlImage = "https://commons.wikimedia.org/wiki/Special:FilePath/01_Guacamole_Nachos.jpg?width=500",
            numOfRating = 215
        ),
        Food(
            Name = "Fresh Garden",
            Price = "$14.00",
            City = "Portland",
            Distance = 1.8,
            rating = 4.5f,
            urlImage = "https://commons.wikimedia.org/wiki/Special:FilePath/Bunter_Salatteller_mit_Rumpsteak_und_Champignons.JPG?width=500",
            numOfRating = 110
        ),
        Food(
            Name = "Tokyo Ramen",
            Price = "$21.00",
            City = "San Diego",
            Distance = 3.6,
            rating = 4.9f,
            urlImage = "https://commons.wikimedia.org/wiki/Special:FilePath/Bun_Bo_%282093373993%29.jpg?width=500",
            numOfRating = 320
        ),
        Food(
            Name = "Healthy Bowl",
            Price = "$13.50",
            City = "San Jose",
            Distance = 1.4,
            rating = 4.3f,
            urlImage = "https://commons.wikimedia.org/wiki/Special:FilePath/Flexitarianism.jpg?width=500",
            numOfRating = 95
        ),
        Food(
            Name = "Street Food Hub",
            Price = "$11.00",
            City = "Atlanta",
            Distance = 2.1,
            rating = 4.2f,
            urlImage = "https://commons.wikimedia.org/wiki/Special:FilePath/Buraco_quente_sandwiches.jpg?width=500",
            numOfRating = 140
        ),
        Food(
            Name = "Italian Kitchen",
            Price = "$29.00",
            City = "Philadelphia",
            Distance = 5.0,
            rating = 4.8f,
            urlImage = "https://commons.wikimedia.org/wiki/Special:FilePath/Cannoli_with_chocolate.jpg?width=500",
            numOfRating = 230
        ),
        Food(
            Name = "Morning Breakfast",
            Price = "$16.50",
            City = "Nashville",
            Distance = 1.9,
            rating = 4.4f,
            urlImage = "https://commons.wikimedia.org/wiki/Special:FilePath/A_lunch_platter_of_Assamese_cuisine.jpg?width=500",
            numOfRating = 125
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
        val randomUrl = foods.randomOrNull()?.urlImage ?: "https://images.unsplash.com/photo-1504674900247-0877df9cc836?w=400"
        val formattedPrice = if (price.startsWith("$")) price else "$$price"

        return Food(
            Name = name,
            Price = formattedPrice,
            City = city,
            Distance = distance,
            rating = (35..50).random() / 10f,
            urlImage = randomUrl,
            numOfRating = (15..250).random()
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
