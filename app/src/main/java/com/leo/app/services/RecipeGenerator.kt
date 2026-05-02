package com.leo.app.services

class RecipeGenerator {
    // In production, this calls Gemini API to generate recipes based on weight, allergens, and goals.

    suspend fun generateMealPlan(weightKg: Float, allergens: List<String>, goal: String): List<Recipe> {
        // Mock generation
        return listOf(
            Recipe(
                title = "High-Protein Lentil Bowl",
                calories = 650,
                ingredients = listOf("Lentils", "Spinach", "Quinoa", "Olive Oil"),
                instructions = "Boil lentils. Mix with quinoa and spinach. Drizzle oil."
            ),
            Recipe(
                title = "Focus Keto Salmon",
                calories = 550,
                ingredients = listOf("Salmon", "Asparagus", "Butter"),
                instructions = "Bake salmon at 400F for 15 mins. Roast asparagus."
            )
        )
    }
}

data class Recipe(
    val title: String,
    val calories: Int,
    val ingredients: List<String>,
    val instructions: String
)
