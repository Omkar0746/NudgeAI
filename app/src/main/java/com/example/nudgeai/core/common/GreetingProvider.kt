package com.example.nudgeai.core.common

import javax.inject.Inject

class GreetingProvider @Inject constructor() {
    fun getGreeting(): String = "Welcome to NudgeAI! Ready to capture your tasks."
}