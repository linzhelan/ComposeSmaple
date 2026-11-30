package top.suzhelan.composesmaple.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import top.suzhelan.composesmaple.ui.LocalNavigator
import top.suzhelan.composesmaple.ui.SettingKey


@Composable
fun HomeScreen() {
    val nav = LocalNavigator.current
    Scaffold { safePadding ->
        Column(
            modifier = Modifier.padding(safePadding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            OutlinedButton(onClick = { nav.navigate(SettingKey("form Home")) }) {
                Text("Go to Setting")
            }
        }
    }
}
