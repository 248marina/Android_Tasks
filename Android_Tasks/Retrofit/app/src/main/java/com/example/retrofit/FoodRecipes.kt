// YApi QuickType插件生成，具体参考文档:https://plugins.jetbrains.com/plugin/18847-yapi-quicktype/documentation

package com.example.retrofit

data class FoodRecipes (
    val recipes: List<Recipe>,
    val total: Long,
    val limit: Long,
    val skip: Long
)

data class Recipe (
    val cookTimeMinutes: Long,
    val instructions: List<String>,
    val image: String,
    val prepTimeMinutes: Long,
    val caloriesPerServing: Long,
    val rating: Double,
    val mealType: List<String>,
    val cuisine: String,
    val userID: Long,
    val tags: List<String>,
    val difficulty: Difficulty,
    val servings: Long,
    val reviewCount: Long,
    val name: String,
    val ingredients: List<String>,
    val id: Long
)

enum class Difficulty {
    Easy,
    Medium
}
