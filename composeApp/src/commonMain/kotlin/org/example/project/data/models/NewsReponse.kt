package org.example.project.data.models

import kotlinx.serialization.Serializable


data class NewsResponse(
    val status: String,
    val totalResults: Int,
    val articles: List<Article>
)


data class Article(
    val source: Source?,
    val author: String? = null,
    val title: String? = null,
    val description: String? = null,
    val url: String? = null,
    val urlToImage: String? = null,
    val publishedAt: String? = null,
    val content: String? = null
)


data class Source(
    val id: String? = null,
    val name: String? = null
)
