package org.example.project.ui.screens.global

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.project.data.NewsRepository
import org.example.project.data.NewsRepositoryImpl
import org.example.project.data.models.NewsResponse
import org.example.project.remoteService.ApiResult


data class NewsUiState(
    val isLoading: Boolean = false,
    val articles: NewsResponse? = null,
    val error: String? = null
)

open class GlobalViewModel(
    private val newsRepository: NewsRepository = NewsRepositoryImpl()
) {

    private val _uiState = MutableStateFlow(NewsUiState())
    val uiState: StateFlow<NewsUiState> = _uiState

    protected val viewModelScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    open fun onCleared() {
        viewModelScope.cancel()
    }


    fun loadNews() {
        _uiState.update { it.copy(isLoading = true, error = null) }

        viewModelScope.launch {
            when (val result =  newsRepository.newsResponse()) {
                is ApiResult.Success -> _uiState.update {
                    it.copy(
                        isLoading = false,
                        articles = result.data,
                        error = null
                    )
                }

                is ApiResult.Error -> _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = result.message ?: "something went wrong"
                    )
                }
            }
        }
    }
}