package org.example.project.mappers

import org.example.project.data.models.Article
import org.example.project.data.models.NewsResponse
import org.example.project.data.models.Source
import org.example.project.remoteService.dto.ArticleDto
import org.example.project.remoteService.dto.NewsResponseDto
import org.example.project.remoteService.dto.SourceDto


fun NewsResponseDto.toDomain() = NewsResponse(
    status = status,
    totalResults = totalResults,
    articles = articles.map { it.toDomain() }
)

fun ArticleDto.toDomain() = Article(
    source = source.toDomain(),
    author = author,
    title = title,
    description = description,
    url = url,
    urlToImage = urlToImage,
    publishedAt = publishedAt,
    content = content
)

fun SourceDto?.toDomain() = this?.let {
    Source(
        id = id, name = name
    )
}