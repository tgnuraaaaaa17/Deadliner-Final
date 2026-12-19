package com.example.deadliner

import android.app.Application
import com.example.deadliner.di.appModule
import com.example.deadliner.di.networkModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import com.example.deadliner.di.firebaseModule

class DeadlinerApp : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger()
            androidContext(this@DeadlinerApp)
            modules(networkModule, appModule, firebaseModule)        }
    }
}