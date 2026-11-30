package top.suzhelan.composesmaple.ui.home

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBox
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import top.suzhelan.composesmaple.ui.LocalNavigator
import top.suzhelan.composesmaple.ui.SettingKey


@Composable
fun HomeScreen() {
    Scaffold { safePadding ->
        HomeContent(
            modifier = Modifier.padding(safePadding)
        )
    }
}

enum class AppDestinations(
    val label: String,
    val icon: ImageVector,
) {
    HOME("Home", Icons.Outlined.Home),
    FAVORITES("Favorites", Icons.Outlined.Favorite),
    PROFILE("Profile", Icons.Outlined.AccountBox),
}

@PreviewScreenSizes
@Composable
private fun HomeContent(
    modifier: Modifier = Modifier
) {
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.HOME) }
    NavigationSuiteScaffold(
        modifier = modifier,
        navigationSuiteItems = {
            AppDestinations.entries.forEach {
                item(
                    icon = {
                        Icon(
                            it.icon,
                            contentDescription = it.label
                        )
                    },
                    label = { Text(it.label) },
                    selected = it == currentDestination,
                    onClick = { currentDestination = it }
                )
            }
        }
    ) {
        when (currentDestination) {
            AppDestinations.HOME -> {
                val nav = LocalNavigator.current
                Button(onClick = {
                    nav.navigate(SettingKey("from Home"))
                }) { Text("Go to Setting") }
            }

            AppDestinations.FAVORITES -> Text("Favorites")
            AppDestinations.PROFILE -> Text("Profile")
        }

    }
}


