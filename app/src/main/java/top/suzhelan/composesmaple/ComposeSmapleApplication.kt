package top.suzhelan.composesmaple

import android.app.Application
import com.tencent.mmkv.MMKV

class ComposeSmapleApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        MMKV.initialize(this)
    }
}
