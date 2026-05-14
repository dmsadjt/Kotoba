package com.dmsadjt.kotoba.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface MemoDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(memo: Memo)

    @Query("SELECT * FROM memos ORDER BY savedAt DESC")
    suspend fun getAll(): List<Memo>
}