package com.jrgifford.businesscardmvvm.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.jrgifford.businesscardmvvm.ui.theme.BusinessCardMVVMTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val vm: CardViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                vm.effects.collect { effect ->
                    when (effect) {
                        is UiEffect.Share -> shareText(effect.text)
                    }
                }
            }
        }

        setContent {
            BusinessCardMVVMTheme {
                val state by vm.state.collectAsStateWithLifecycle()
                BusinessCardScreen(
                    state = state,
                    onShare = vm::onShareClicked
                )
            }
        }
    }


    private fun shareText(text: String) {
        val intent = Intent(Intent.ACTION_SEND).apply {
            putExtra(Intent.EXTRA_TEXT, text)
            putExtra(Intent.EXTRA_SUBJECT, "Contact info")
        }
        startActivity(Intent.createChooser(intent, "Share contact"))
    }
}