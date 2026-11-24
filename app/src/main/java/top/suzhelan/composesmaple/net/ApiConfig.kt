package top.suzhelan.composesmaple.net

import top.suzhelan.composesmaple.core.datastore.TokenManager

data class ApiConfig(
    val baseUrl: String,
    val tokenName: String,
    val token: String
) {
    companion object {
        const val BASE_URL = "https://api.example.com"

        const val TOKEN_NAME = "auth-token"
        fun getNetPreferences(): ApiConfig {
            return ApiConfig(
                baseUrl = BASE_URL,
                tokenName = TOKEN_NAME,
                token = TokenManager.getToken()
            )
        }
    }
}