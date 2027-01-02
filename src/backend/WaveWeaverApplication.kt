package com.example

import android.app.Application
import com.example.data.DocumentRepository
import com.google.firebase.firestore.FirebaseFirestore

class AppContainer(application: Application) {
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance(
        application.getString(R.string.firestore_database_id)
    )
    val documentRepository: DocumentRepository = DocumentRepository(firestore)
}

class WaveWeaverApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
