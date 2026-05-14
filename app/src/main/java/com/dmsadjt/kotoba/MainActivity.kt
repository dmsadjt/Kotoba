package com.dmsadjt.kotoba

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import com.dmsadjt.kotoba.data.DictionaryDao
import com.dmsadjt.kotoba.data.Memo
import com.dmsadjt.kotoba.data.MemoDao
import com.dmsadjt.kotoba.ui.theme.KotobaTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @Inject
    lateinit var dictionaryDao: DictionaryDao

    @Inject
    lateinit var memoDao: MemoDao

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        handleIntent(intent)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        handleIntent(intent)

        setContent {
            KotobaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }

    private fun handleIntent(intent: Intent) {
        if (intent.action == Intent.ACTION_SEND) {
            lifecycleScope.launch {
                val sharedWord = intent.getStringExtra(Intent.EXTRA_TEXT)

                if (sharedWord != null ) {
                    val entry = dictionaryDao.lookup(sharedWord)
                    if (entry != null) {
                        val memo = Memo(
                            word = entry.word,
                            reading = entry.reading,
                            meaning = entry.meaning
                        )
                        memoDao.insert(memo)
                        Log.d("Kotoba", "Saved: $memo")
                    } else {
                        Log.d("Kotoba", "Word not found: $sharedWord")
                    }
                }
            }
        }

    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    KotobaTheme {
        Greeting("Android")
    }
}