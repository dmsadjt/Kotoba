package com.dmsadjt.kotoba.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "dictionary")
data class DictionaryEntry(
    @PrimaryKey val id: Int,
    val word: String,
    val reading: String,
    val meaning: String
)