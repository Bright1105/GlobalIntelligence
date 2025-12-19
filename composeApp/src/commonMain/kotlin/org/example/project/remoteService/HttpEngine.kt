package org.example.project.remoteService

import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngineFactory
import io.ktor.client.plugins.HttpRequestRetry
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.accept
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

//Authorization: ea5aed03c1764697bf326de5cc2b9c56
//NEWSAPIORGKEY=ea5aed03c1764697bf326de5cc2b9c56

//
expect fun getPlatformEngine(): HttpClientEngineFactory<*>



object NetworkClient {

    val http: HttpClient by lazy {
        HttpClient(getPlatformEngine()) {


            install(ContentNegotiation) {
                json(
                    Json  {
                        ignoreUnknownKeys = true
                        isLenient = false
                        prettyPrint = false
                        explicitNulls = false
                    }
                )
            }


            install(HttpTimeout) {
                requestTimeoutMillis = 30_000
            }


            install(HttpRequestRetry) {
                retryOnServerErrors(maxRetries = 1)
                exponentialDelay()
            }

            install(Logging) {
                level = LogLevel.INFO
                logger = object : Logger {
                    override fun log(message: String) {}
                }
            }

            defaultRequest {
                accept(ContentType.Application.Json)
                contentType(ContentType.Application.Json)
            }
        }
    }
}