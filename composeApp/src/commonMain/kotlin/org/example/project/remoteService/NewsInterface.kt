package org.example.project.remoteService

import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import org.example.project.remoteService.dto.NewsResponseDto


sealed class ApiResult<out T> {
    data class Success<T>(val data: T): ApiResult<T>()
    data class Error(val message: String?, val code: Int? = null) : ApiResult<Nothing>()
}

suspend inline fun <reified  T> safeApiCall(
    crossinline request: suspend () -> HttpResponse
) : ApiResult<T> =
    try {
        val response = request()
        if (response.status.value in 200..299) {
            ApiResult.Success(response.body())
        } else {
            ApiResult.Error(response.bodyAsText(), response.status.value)
        }
    } catch (e: Throwable) {
        ApiResult.Error(e.message)
    }


interface NewsInterface {
    suspend fun getNews(): ApiResult<NewsResponseDto>
}

class NewsService : NewsInterface {
    override suspend fun getNews(): ApiResult<NewsResponseDto> {
        return safeApiCall {
            NetworkClient.http.get("https://newsapi.org/v2/everything?q=bitcoin&pageSize=10&apiKey=ea5aed03c1764697bf326de5cc2b9c56")
        }
    }
}
