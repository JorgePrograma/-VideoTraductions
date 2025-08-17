package org.innovation.mobile.presentation.store

data class LoadingState(
    val isLoading : Boolean = false,
    val error : String? = null
)
