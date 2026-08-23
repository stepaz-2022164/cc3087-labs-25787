package edu.uvg.laboratorios_cc3087_25787.model

data class Article(
    val author: String,
    val title: String,
    val excerpt: String,
    val readingMinutes: Int,
    val date: String,
    val previewColor: Long,
    val avatarColor: Long,
    val isAuthorFollowed: Boolean,
    val isFeatured: Boolean
) {

}