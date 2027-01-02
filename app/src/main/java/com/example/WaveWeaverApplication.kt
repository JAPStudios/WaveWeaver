package com.example

import android.app.Application
import com.example.data.AuthorPreferences
import com.example.data.DocumentRepository
import com.example.data.WaveWeaverDatabase

class AppContainer(application: Application) {
    private val database: WaveWeaverDatabase = WaveWeaverDatabase.getInstance(application)
    val documentRepository: DocumentRepository = DocumentRepository(database.documentDao())
    val authorPreferences: AuthorPreferences = AuthorPreferences(application)
}

class WaveWeaverApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
