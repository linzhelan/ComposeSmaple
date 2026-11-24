package top.suzhelan.composesmaple.core.datastore

import top.suzhelan.composesmaple.util.ConfigManager

object TokenManager {

    private val config get() = ConfigManager("config")

    private const val TOKEN_KEY = "auth_token"

    fun getToken(): String {
        return config.get(TOKEN_KEY, "")
    }

    fun saveToken(token: String) {
        config.set(TOKEN_KEY, token)
    }
}