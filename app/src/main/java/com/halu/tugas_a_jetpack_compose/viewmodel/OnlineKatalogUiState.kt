package com.halu.tugas_a_jetpack_compose.viewmodel

import com.halu.tugas_a_jetpack_compose.model.OnlineBook

data class OnlineCatalogUiState(
    val query: String = "android programming",
    val books: List<OnlineBook> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val hasSearched: Boolean = false
)