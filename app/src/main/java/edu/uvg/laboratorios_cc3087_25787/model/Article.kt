package edu.uvg.laboratorios_cc3087_25787.model

data class Article(
    val author: String,
    val title: String,
    val excerpt: String,
    val readingTime: Int,
    val publicationDate: String,
    val previewColor: Long,
    val avatarColor: Long
) {

}