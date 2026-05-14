package com.dmsadjt.kotoba.data

import android.R.attr.value
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "memos", indices = [Index(value = ["word"], unique = true)])
data class Memo (
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val word: String,
    val reading: String,
    var meaning: String,
    val savedAt: Long = System.currentTimeMillis()
)