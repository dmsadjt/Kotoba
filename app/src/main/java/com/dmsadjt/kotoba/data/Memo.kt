package com.dmsadjt.kotoba.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Memo (
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val word: String,
    val reading: String,
    var meaning: String,
    val savedAt: Long = System.currentTimeMillis()
)