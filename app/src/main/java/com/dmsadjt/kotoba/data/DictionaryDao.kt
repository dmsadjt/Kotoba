package com.dmsadjt.kotoba.data

import androidx.room.Dao
import androidx.room.Query

@Dao
interface DictionaryDao {
    @Query("SELECT * FROM dictionary WHERE word = :word LIMIT 1")
    suspend fun lookup(word: String): DictionaryEntry?
}