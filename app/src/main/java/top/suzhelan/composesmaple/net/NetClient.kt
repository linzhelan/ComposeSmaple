package top.suzhelan.composesmaple.net

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.HttpException
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import java.io.IOException
import java.util.concurrent.TimeUnit

/**
 * 后端约定固定请求体
 */
@Serializable
data class ApiEnvelope<T>(
    val code: Int,
    val msg: String = "",
    val data: T? = null,
    val timestamp: Long = 0,
)

class ApiException(val code: Int, override val message: String) : IOException(message)

val HttpJsonDecoder = Json {
    //忽略未知jsonKey
    ignoreUnknownKeys = true
    //是否将null的属性写入json 默认true
    explicitNulls = true
    //是否使用默认值 默认false
    encodeDefaults = true
    //是否格式化json
    prettyPrint = true
    //宽容解析模式 可以解析不规范的json格式
    isLenient = false
}


class NetClient {
    companion object {
        /**
         * 单实例
         */
        private var instance: NetClient? = null
        fun getInstance(): NetClient {
            if (instance == null) {
                instance = NetClient()
            }
            return instance!!
        }
    }

    private val client = OkHttpClient.Builder()
        .connectTimeout(20, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(120, TimeUnit.SECONDS).build()

    private fun buildService(session: ApiConfig): ApiService {
        val requestClient = client.newBuilder()
            .addInterceptor { chain ->
                val builder = chain.request().newBuilder()
                if (session.token.isNotBlank()) {
                    builder.header(session.tokenName, session.token)
                }
                chain.proceed(builder.build())
            }.build()
        return Retrofit.Builder()
            .baseUrl(session.baseUrl)
            .client(requestClient)
            .addConverterFactory(HttpJsonDecoder.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(ApiService::class.java)
    }

    private suspend fun <T> request(
        session: ApiConfig,
        block: suspend (ApiService) -> ApiEnvelope<T>,
    ): T? {

        val envelope = try {
            block(buildService(session))
        } catch (e: HttpException) {
            // HTTP 400、401、403、500 等异常
            val error = e.response()?.errorBody()?.use { body ->
                runCatching {
                    HttpJsonDecoder.decodeFromString<ApiEnvelope<JsonElement>>(
                        body.string()
                    )
                }.getOrNull()
            }
            val code = error?.code ?: e.code()//优先用业务码，如果没业务码用http码
            if (code == 401) {
                // TODO 清除登录状态
            }
            throw ApiException(
                code = code,
                message = error?.msg?.takeIf { it.isNotBlank() }
                    ?: e.message()
            )
        }
        // HTTP 请求成功，但业务 code 可能失败
        val code = envelope.code
        if (code == 401) {
            // TODO 清除登录状态
        }
        if (code != 200) {
            throw ApiException(
                code = code,
                message = envelope.msg.ifBlank { "请求失败" }
            )
        }
        return envelope.data
    }

    suspend fun <T : Any> required(
        block: suspend (ApiService) -> ApiEnvelope<T>,
    ): T {
        return request(session = ApiConfig.getNetPreferences(), block = block)
            ?: throw ApiException(200, "服务返回的数据不完整")
    }
}
