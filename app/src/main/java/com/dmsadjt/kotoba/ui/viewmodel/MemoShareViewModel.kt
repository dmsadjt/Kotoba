package com.dmsadjt.kotoba.ui.viewmodel

import android.app.Application
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.dmsadjt.kotoba.data.DictionaryDao
import com.dmsadjt.kotoba.data.Memo
import com.dmsadjt.kotoba.data.MemoDao
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MemoShareViewModel @Inject constructor(
    private val memoDao: MemoDao,
    private val dictionaryDao: DictionaryDao,
    private val application: Application
) : AndroidViewModel(application) {
    var result by mutableStateOf<ShareResult>(ShareResult.Loading)
        private set

    fun handleSharedWord(word: String) {
        viewModelScope.launch {
            var sharedWord = dictionaryDao.lookup(word)
            if (sharedWord == null) {
                result = ShareResult.NotFound
                return@launch
            }

            val memo = Memo(
                word = sharedWord.word,
                reading = sharedWord.reading,
                meaning = sharedWord.meaning
            )

            var insertResult : Long = memoDao.insert(memo)

            result = ShareResult.Success(memo, insertResult != -1L)
            extractToClipBoard(memo)
        }
    }

    private fun extractToClipBoard(memo: Memo) {
        val clipboard = application.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip =
            ClipData.newPlainText("kotoba", "${memo.word} • ${memo.reading}\n ${memo.meaning}")
        clipboard.setPrimaryClip(clip)
    }
}

sealed class ShareResult {
    object Loading : ShareResult()
    data class Success(val memo: Memo, val isNew: Boolean) : ShareResult()
    object NotFound : ShareResult()
}