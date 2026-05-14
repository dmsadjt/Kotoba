package com.dmsadjt.kotoba.data.di

import android.content.Context
import androidx.room.Room
import com.dmsadjt.kotoba.data.AppDatabase
import com.dmsadjt.kotoba.data.DictionaryDao
import com.dmsadjt.kotoba.data.MemoDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context) : AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "kotoba.db"
        )
            .createFromAsset("jmdict.db")
            .build()
    }

    @Provides
    fun provideDictionaryDao(db: AppDatabase): DictionaryDao = db.dictionaryDao()

    @Provides
    fun provideMemoDao(db: AppDatabase): MemoDao = db.memoDao()
}