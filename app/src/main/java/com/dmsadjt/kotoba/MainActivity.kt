package com.dmsadjt.kotoba

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.dmsadjt.kotoba.ui.screen.MemoListScreen
import com.dmsadjt.kotoba.ui.screen.MemoShareScreen
import com.dmsadjt.kotoba.ui.theme.KotobaTheme
import com.dmsadjt.kotoba.ui.viewmodel.MainViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val mainViewModel : MainViewModel by viewModels()

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        if (intent.action == Intent.ACTION_SEND) {
            getSharedWord()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        if (intent.action == Intent.ACTION_SEND) {
            getSharedWord()
        }

        setContent {
            KotobaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val sharedWord = mainViewModel.sharedWord
                    if (sharedWord != null) {
                        MemoShareScreen(
                            word = sharedWord,
                            modifier = Modifier.padding(innerPadding),
                            onDismiss = {
                                mainViewModel.clearSharedWord()
                                finish()
                            }
                        )
                    } else {
                        MemoListScreen(modifier = Modifier.padding(innerPadding))
                    }
                }
            }
        }
    }

    private fun getSharedWord() {
        val word = intent.getStringExtra(Intent.EXTRA_TEXT)
        if (word != null) {
            mainViewModel.updateSharedWord(word)
        }
    }
}