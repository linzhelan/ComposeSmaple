package top.suzhelan.composesmaple.ui

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey

val LocalNavigator = staticCompositionLocalOf<AppNavigator> {
    error("Navigator not provided")
}

class AppNavigator(
    val backStack: NavBackStack<NavKey>
) {
    // 当前栈顶页面
    val currentKey: NavKey?
        get() = backStack.lastOrNull()

    // 获取整个 BackStack
    fun getBackStack(): List<NavKey> {
        return backStack.toList()
    }

    fun navigate(key: NavKey) {
        backStack.add(key)
    }

    fun popBackStack() {
        if (backStack.size > 1) {
            backStack.removeLastOrNull()
        }
    }
}