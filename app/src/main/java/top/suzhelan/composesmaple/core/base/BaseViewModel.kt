package top.suzhelan.composesmaple.core.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import top.suzhelan.composesmaple.core.ui.UiState
import top.suzhelan.composesmaple.net.ApiException
import java.io.IOException
import kotlin.coroutines.cancellation.CancellationException

abstract class BaseViewModel : ViewModel() {

    protected fun <T> launchRequest(
        state: MutableStateFlow<UiState<T>>,
        request: suspend () -> T
    ) {
        viewModelScope.launch {
            state.value = UiState.Loading
            try {
                val result = request()
                state.value = UiState.Success(result)
            } catch (e: CancellationException) {
                // 协程取消必须继续向上抛出
                throw e
            } catch (e: ApiException) {
                state.value = UiState.Error(
                    code = e.code,
                    message = e.message
                )
            } catch (e: IOException) {
                state.value = UiState.Error(
                    message = e.message ?: "网络连接失败"
                )
            } catch (e: Exception) {
                state.value = UiState.Error(
                    message = e.message ?: "未知错误"
                )
            }
        }
    }
}