package com.jjx51.workshoptesting

import android.app.Application
import com.jjx51.workshoptesting.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class TestingWorkshopApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@TestingWorkshopApp)
            modules(appModule)
        }
    }
}
