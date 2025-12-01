package com.example.post7_060
data class Book(
    val id: Int,
    val title: String,
    val author: String,
    val publishedDate: String,
    val pages: Int,
    val rating: Float,
    val description: String,
    val coverResId: Int,
    val genre: String
) {
    fun getFullTitle(): String = "Harry Potter $title"
    fun getPagesFormatted(): String = "$pages pages"
    fun getFormattedRating(): String = "%.1f/5.0".format(rating)
    fun getFormattedDate(): String {
        return try {
            val parts = publishedDate.split(" ")
            if (parts.size >= 3) {
                "${parts[0]} ${parts[1]}, ${parts[2]}"
            } else {
                publishedDate
            }
        } catch (e: Exception) {
            publishedDate
        }
    }
}