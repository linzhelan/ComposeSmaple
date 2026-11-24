package top.suzhelan.composesmaple.core.ui

sealed interface UiState<out T> {

    // 初始状态
    data object NotLoading : UiState<Nothing>

    // 加载中
    data object Loading : UiState<Nothing>

    // 请求成功
    data class Success<T>(
        val data: T
    ) : UiState<T>

    // 请求失败
    data class Error(
        val code: Int = -1,
        val message: String
    ) : UiState<Nothing>
}