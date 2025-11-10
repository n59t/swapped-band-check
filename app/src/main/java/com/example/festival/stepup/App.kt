package com.example.festival.stepup

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("swapped-band-check", "engine ready=$ok ($message)") }
    }
}
