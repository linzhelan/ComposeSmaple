package top.suzhelan.composesmaple.ui

import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable
import top.suzhelan.composesmaple.ui.home.HomeScreen
import top.suzhelan.composesmaple.ui.settings.SettingScreen

@Serializable
data object HomeKey : NavKey

@Serializable
data class SettingKey(val title: String) : NavKey


@Composable
fun MainScreen() {
    val backStack = rememberNavBackStack(HomeKey)
    val navigator = remember(backStack) {
        AppNavigator(backStack)
    }
    CompositionLocalProvider(
        LocalNavigator provides navigator
    ) {
        NavDisplay(
            backStack = backStack,
            onBack = navigator::popBackStack,
            // 普通前进动画
            transitionSpec = {
                slideInHorizontally(
                    initialOffsetX = { it },
                    animationSpec = tween(350)
                ) togetherWith slideOutHorizontally(
                    targetOffsetX = { -it / 4 },
                    animationSpec = tween(350)
                )
            },
            // 普通返回动画
            popTransitionSpec = {
                slideInHorizontally(
                    initialOffsetX = { -it / 4 },
                    animationSpec = tween(350)
                ) togetherWith slideOutHorizontally(
                    targetOffsetX = { it },
                    animationSpec = tween(350)
                )
            },
            // 预测性返回动画
            predictivePopTransitionSpec = {
                slideInHorizontally(
                    initialOffsetX = { -it / 4 },
                    animationSpec = tween(350)
                ) togetherWith slideOutHorizontally(
                    targetOffsetX = { it },
                    animationSpec = tween(350)
                )
            },
            entryProvider = entryProvider {
                entry<HomeKey> {
                    HomeScreen()
                }
                entry<SettingKey> { key ->
                    SettingScreen(key.title)
                }
            }
        )
    }

}
