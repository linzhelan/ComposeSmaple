package top.suzhelan.composesmaple.ui.settings

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import top.suzhelan.composesmaple.core.base.BaseViewModel
import top.suzhelan.composesmaple.core.ui.UiState
import top.suzhelan.composesmaple.net.NetClient

class SettingViewModel : BaseViewModel() {

    private val _userName = MutableStateFlow<UiState<String>>(UiState.NotLoading)
    val userName = _userName.asStateFlow()

    fun getUserName() {
        launchRequest(_userName) {
            NetClient.getInstance().required { api ->
                api.getUserName()
            }
        }
    }
}