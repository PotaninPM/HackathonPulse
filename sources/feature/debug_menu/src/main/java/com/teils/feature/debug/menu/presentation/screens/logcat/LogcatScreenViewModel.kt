package com.teils.feature.debug.menu.presentation.screens.logcat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khorosho.core.network.data.source.prefs.MocksPreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.io.BufferedReader
import java.io.InputStreamReader
import javax.inject.Inject

@HiltViewModel
internal class LogcatScreenViewModel @Inject constructor(
    private val mocksPreferences: MocksPreferences,
) : ViewModel() {

    private val _logs = MutableStateFlow<List<String>>(emptyList())
    val logs: StateFlow<List<String>> = _logs

    init {
        viewModelScope.launch(Dispatchers.IO) {
            val logs = mutableListOf<String>()

            try {
                val process = Runtime.getRuntime().exec("logcat -d")
                val reader = BufferedReader(InputStreamReader(process.inputStream))

                reader.forEachLine {
                    logs.add(it)
                }
            } catch (e: Exception) {
                logs.add("Error reading logs: ${e.message}")
            }

            _logs.value = logs
        }
    }
}