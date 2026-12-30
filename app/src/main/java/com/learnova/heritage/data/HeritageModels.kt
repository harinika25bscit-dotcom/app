package com.learnova.heritage.data

/**
 * Categories of cultural and historical heritage featured in Learnova.
 */
enum class HeritageCategory(val label: String) {
    MONUMENTS("Monuments"),
    TRADITIONS("Living Traditions"),
    CIVILIZATIONS("Civilizations")
}

/**
 * Represents a single heritage site, monument, or cultural tradition.
 */
data class HeritageItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val location: String,
    val era: String,
    val category: HeritageCategory,
    val unescoStatus: String,
    val summary: String,
    val highlights: List<String>,
    val funFact: String
)

/**
 * Represents a multiple-choice quiz question about world heritage.
 */
data class QuizQuestion(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)
