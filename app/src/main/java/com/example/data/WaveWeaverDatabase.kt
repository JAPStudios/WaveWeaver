package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [DocumentEntity::class],
    version = 1,
    exportSchema = false
)
abstract class WaveWeaverDatabase : RoomDatabase() {
    abstract fun documentDao(): DocumentDao

    companion object {
        @Volatile
        private var INSTANCE: WaveWeaverDatabase? = null

        fun getInstance(context: Context): WaveWeaverDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    WaveWeaverDatabase::class.java,
                    "waveweaver.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
