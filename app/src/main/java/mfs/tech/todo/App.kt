package mfs.tech.todo

import android.app.Application
import mfs.tech.todo.data.DataModule
import mfs.tech.todo.list.ListModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class App : Application() {

    private val appModules = listOf(DataModule, ListModule)

    override fun onCreate() {
        super.onCreate()
        startKoin {
            modules(appModules)
            androidContext(this@App)
            androidLogger(level = Level.DEBUG)
        }
    }
}