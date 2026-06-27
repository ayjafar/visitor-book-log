package com.example.carehome.audit

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("visitor-book-log", "engine ready=$ok ($message)") }
    }
}
