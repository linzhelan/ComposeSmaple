package top.suzhelan.composesmaple.util

import com.tencent.mmkv.MMKV
import kotlinx.serialization.KSerializer
import kotlinx.serialization.json.Json
import kotlinx.serialization.serializer
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

/**
 * 使用方法
 * ```
 * val persistentConfigManager = PersistentConfigManager()
 * persistentConfigManager.set("config", "customConfig")
 * val config = persistentConfigManager.get("config", "defaultConfig")
 * var delegatedConfig by persistentConfigManager.value("config", "defaultConfig")
 * ```
 */
class ConfigManager(
    fileName: String = defaultFileName
) {
    companion object {
        var defaultFileName = "config"
    }

    val mmkv: MMKV = MMKV.mmkvWithID(fileName)

    /** 键不存在时返回 [default]。同一个键读写时应使用相同的类型及可空性。 */
    inline fun <reified T> get(key: String, default: T): T =
        MMKVDelegate.read(mmkv, key, default, serializerFor<T>())

    /** 返回 MMKV 的写入结果。 */
    inline fun <reified T> set(key: String, value: T): Boolean =
        MMKVDelegate.write(mmkv, key, value, serializerFor<T>())

    inline fun <reified T> value(key: String, default: T): ReadWriteProperty<Any?, T> =
        MMKVDelegate(key, default, serializerFor<T>(), mmkv)

    inline fun <reified T> serializerFor(): KSerializer<T>? =
        when (T::class) {
            String::class, Int::class, Long::class,
            Boolean::class, Float::class, Double::class -> if (null is T) serializer<T>() else null

            else -> serializer<T>()
        }
}

class MMKVDelegate<T>(
    private val key: String,
    private val default: T,
    private val serializer: KSerializer<T>?,
    private val mmkv: MMKV
) : ReadWriteProperty<Any?, T> {
    companion object {
        val json = Json {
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

        @Suppress("UNCHECKED_CAST")
        fun <T> read(mmkv: MMKV, key: String, default: T, serializer: KSerializer<T>?): T {
            if (serializer != null) {
                val data = mmkv.decodeString(key) ?: return default
                return json.decodeFromString(serializer, data)
            }
            return when (default) {
                is String -> mmkv.decodeString(key, default) ?: default
                is Int -> mmkv.decodeInt(key, default)
                is Long -> mmkv.decodeLong(key, default)
                is Boolean -> mmkv.decodeBool(key, default)
                is Float -> mmkv.decodeFloat(key, default)
                is Double -> mmkv.decodeDouble(key, default)
                else -> default
            } as T
        }

        fun <T> write(mmkv: MMKV, key: String, value: T, serializer: KSerializer<T>?): Boolean {
            if (serializer != null) {
                return mmkv.encode(key, json.encodeToString(serializer, value))
            }
            return when (value) {
                is String -> mmkv.encode(key, value)
                is Int -> mmkv.encode(key, value)
                is Long -> mmkv.encode(key, value)
                is Boolean -> mmkv.encode(key, value)
                is Float -> mmkv.encode(key, value)
                is Double -> mmkv.encode(key, value)
                else -> false
            }
        }
    }

    override fun getValue(thisRef: Any?, property: KProperty<*>): T =
        read(mmkv, key, default, serializer)

    override fun setValue(thisRef: Any?, property: KProperty<*>, value: T) {
        write(mmkv, key, value, serializer)
    }
}
