package com.apps.iatinyfish

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.apps.iatinyfish.ui.deals.DealsApp
import com.apps.iatinyfish.ui.deals.DealsViewModel
import com.apps.iatinyfish.ui.theme.IATinyFishTheme

class MainActivity : ComponentActivity() {
    private val viewModel: DealsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val state by viewModel.state.collectAsState()
            IATinyFishTheme {
                DealsApp(state = state, onEvent = viewModel::onEvent)
            }
        }
    }
}
