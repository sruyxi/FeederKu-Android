package com.example.feederku

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class FeederkuApp : Application() {
    override fun onCreate() {
        super.onCreate()
        instance = this
    }

    companion object {
        lateinit var instance: FeederkuApp
            private set
    }
}
