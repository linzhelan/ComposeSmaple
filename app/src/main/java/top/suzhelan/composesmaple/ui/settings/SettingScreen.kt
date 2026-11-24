package top.suzhelan.composesmaple.ui.settings

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel


@Composable
fun SettingScreen() {
    val viewModel = viewModel<SettingViewModel>()
    val userName by viewModel.userName.collectAsStateWithLifecycle()
}
