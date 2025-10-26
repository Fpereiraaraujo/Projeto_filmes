package com.example.projeto_filmes.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.projeto_filmes.data.model.Movie

@Database(entities = [Movie::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun movieDao(): MovieDao
}
