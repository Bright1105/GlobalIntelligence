package org.example.project.data

import org.example.project.data.models.NewsResponse
import org.example.project.mappers.toDomain
import org.example.project.remoteService.ApiResult
import org.example.project.remoteService.NewsService
import org.example.project.remoteService.dto.NewsResponseDto


interface NewsRepository {
    suspend fun newsResponse() : ApiResult<NewsResponse>
}

class NewsRepositoryImpl(
    private val newsService: NewsService = NewsService()
) : NewsRepository {
    override suspend fun newsResponse(): ApiResult<NewsResponse> {
        return when (val result = newsService.getNews()) {
            is ApiResult.Success -> {
                ApiResult.Success(data = result.data.toDomain())
            }

            is ApiResult.Error -> {
                ApiResult.Error(
                    message = result.message,
                    code = result.code
                )
            }
        }
    }
}