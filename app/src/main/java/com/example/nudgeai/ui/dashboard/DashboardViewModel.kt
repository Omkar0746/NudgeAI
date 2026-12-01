package com.example.nudgeai.ui.dashboard

import androidx.lifecycle.ViewModel
import com.example.nudgeai.core.common.GreetingProvider
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    greetingProvider: GreetingProvider
) : ViewModel() {
    val greetingMessage: String = greetingProvider.getGreeting()
}