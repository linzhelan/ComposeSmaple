package top.suzhelan.composesmaple.ui.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import top.suzhelan.composesmaple.ui.LocalNavigator


@Composable
fun SettingScreen(
    title: String,
) {
    val viewModel = viewModel<SettingViewModel>()
    val userName by viewModel.userName.collectAsStateWithLifecycle()

    val nav = LocalNavigator.current
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text(title) }, navigationIcon = {
                IconButton(onClick = { nav.popBackStack() }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
            })
        }
    ) { safePadding ->
        Column(modifier = Modifier.padding(safePadding)) {
            SwitchItem(title = "Dark Theme", checked = false, onCheckedChange = {})
            SwitchItem(title = "Auto Update", checked = false, onCheckedChange = {})
        }
    }
}

@Composable
fun SwitchItem(title: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(text = title, modifier = Modifier.padding(16.dp))
        Spacer(modifier = Modifier.weight(1f))
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
