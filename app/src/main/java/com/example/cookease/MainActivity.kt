package com.example.cookease

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var recipeAdapter: RecipeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recipesRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val recipes = listOf(
            Recipe(
                "Spicy Chicken Adobo",
                "Chicken, Bay Leaves, Pepper...",
                R.drawable.chicken_adobo
            ),
            Recipe(
                "Beef Stir-Fry",
                "Chicken, Beef Shanto, Pepper...",
                R.drawable.beef_stirfry
            ),
            Recipe(
                "Vegetarian Lasagna",
                "Pasta, Cheese, Tomato Sauce...",
                R.drawable.vegetarian_lasagna
            )
        )

        recipeAdapter = RecipeAdapter(recipes)
        recyclerView.adapter = recipeAdapter
    }
}

data class Recipe(
    val title: String,
    val ingredients: String,
    val imageResId: Int
)