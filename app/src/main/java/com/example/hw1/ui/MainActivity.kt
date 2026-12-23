package com.example.hw1.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.hw1.data.UserPreferences
import com.example.hw1.ui.list.ItemsListScreen
import com.example.hw1.ui.onboarding.OnboardingBottomSheet

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val context = LocalContext.current
                    val viewModel: MainViewModel = viewModel(
                        factory = object : ViewModelProvider.Factory {
                            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                                @Suppress("UNCHECKED_CAST")
                                return MainViewModel(UserPreferences(context.applicationContext)) as T
                            }
                        }
                    )
                    val state = viewModel.uiState.collectAsStateWithLifecycle().value
                    AppRoot(state = state, viewModel = viewModel)
                }
            }
        }
    }
}

@Composable
fun AppRoot(state: MainUiState, viewModel: MainViewModel) {
    val onboardingDone = state.onboardingDone
    if (onboardingDone == null) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    var showOnboarding by remember(onboardingDone) { mutableStateOf(!onboardingDone) }

    Box(Modifier.fillMaxSize()) {
        ItemsListScreen(
            items = state.items,
            sortType = state.sortType,
            onSortSelected = viewModel::changeSortType
        )
    }

    if (showOnboarding) {
        OnboardingBottomSheet(
            onFinish = {
                viewModel.completeOnboarding()
                showOnboarding = false
            }
        )
    }
}