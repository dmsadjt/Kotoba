package com.dmsadjt.kotoba.ui.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor() : ViewModel() {
    var sharedWord by mutableStateOf<String?>(null)
        private set

    fun updateSharedWord(word: String) {
        sharedWord = word
    }

    fun clearSharedWord() {
        sharedWord = null
    }
}