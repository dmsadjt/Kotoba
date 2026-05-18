package com.dmsadjt.kotoba.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MemoDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(memo: Memo) : Long

    @Query("SELECT * FROM memos ORDER BY savedAt DESC")
    fun getAll(): Flow<List<Memo>>

    @Query("SELECT * FROM memos WHERE word LIKE '%' || :query || '%' OR reading LIKE '%' || :query || '%' OR meaning LIKE '%' || :query || '%' ORDER BY savedAt DESC")
    fun search(query: String): Flow<List<Memo>>
}