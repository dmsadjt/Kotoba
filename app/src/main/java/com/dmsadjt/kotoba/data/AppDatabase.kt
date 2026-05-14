package com.dmsadjt.kotoba.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [DictionaryEntry::class, Memo::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun dictionaryDao(): DictionaryDao
    abstract fun memoDao(): MemoDao
}