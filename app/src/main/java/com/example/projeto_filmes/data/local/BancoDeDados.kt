package com.example.projeto_filmes.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Filme::class], version = 1)
abstract class FilmeDatabase : RoomDatabase() {
    abstract fun filmeDao(): FilmeDao

    companion object {
        @Volatile private var instance: FilmeDatabase? = null

        fun getDatabase(context: Context): FilmeDatabase {
            return instance ?: synchronized(this) {
                val inst = Room.databaseBuilder(
                    context.applicationContext,
                    FilmeDatabase::class.java,
                    "filme_db"
                ).build()
                instance = inst
                inst
            }
        }
    }
}
