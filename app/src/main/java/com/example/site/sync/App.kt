package com.example.site.sync

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("site-offline-clockin", "engine ready=$ok ($message)") }
    }
}
