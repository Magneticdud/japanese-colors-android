package it.dandandin.japanesecolors.ui

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import it.dandandin.japanesecolors.data.GameMode
import it.dandandin.japanesecolors.data.colorsData
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

private val STREAK_KEY = intPreferencesKey("streak")
private val MODE_KEY = stringPreferencesKey("mode")
private const val HISTORY_SIZE = 4

data class GameState(
    val currentColorIndex: Int,
    val choices: List<Int>,
    val streak: Int,
    val mode: GameMode,
    val recentHistory: List<Int>,
    val isAnimating: Boolean,
    val lastAnsweredCorrect: Boolean?,
) {
    companion object {
        fun initial() = GameState(
            currentColorIndex = 0,
            choices = listOf(0, 1, 2, 3),
            streak = 0,
            mode = GameMode.Romaji,
            recentHistory = emptyList(),
            isAnimating = false,
            lastAnsweredCorrect = null,
        )
    }
}

class GameViewModel(private val dataStore: DataStore<Preferences>) : ViewModel() {

    private val _state = MutableStateFlow(GameState.initial())
    val state: StateFlow<GameState> = _state.asStateFlow()

    private val rng = java.util.Random()

    init {
        viewModelScope.launch {
            val prefs = dataStore.data.first()
            val streak = prefs[STREAK_KEY] ?: 0
            val modeStr = prefs[MODE_KEY] ?: GameMode.Romaji.name
            val mode = runCatching { GameMode.valueOf(modeStr) }.getOrDefault(GameMode.Romaji)
            _state.update { it.copy(streak = streak, mode = mode) }
            nextRound()
        }
    }

    fun nextRound() {
        val history = _state.value.recentHistory
        val colorIndex = pickColor(history)
        val choices = buildChoices(colorIndex)
        val newHistory = (history + colorIndex).takeLast(HISTORY_SIZE)
        _state.update {
            it.copy(
                currentColorIndex = colorIndex,
                choices = choices,
                recentHistory = newHistory,
                isAnimating = false,
                lastAnsweredCorrect = null,
            )
        }
    }

    fun checkAnswer(choiceIndex: Int) {
        if (_state.value.isAnimating) return
        val st = _state.value
        val isCorrect = st.choices[choiceIndex] == st.currentColorIndex
        val newStreak = if (isCorrect) st.streak + 1 else 0
        _state.update { it.copy(streak = newStreak, isAnimating = true, lastAnsweredCorrect = isCorrect) }
        viewModelScope.launch {
            dataStore.edit { it[STREAK_KEY] = newStreak }
            delay(if (isCorrect) 250L else 500L)
            nextRound()
        }
    }

    fun setMode(mode: GameMode) {
        viewModelScope.launch {
            dataStore.edit { it[MODE_KEY] = mode.name }
            _state.update { it.copy(mode = mode) }
            nextRound()
        }
    }

    private fun pickColor(history: List<Int>): Int {
        val available = colorsData.indices.filter { it !in history }
        return if (available.isEmpty()) rng.nextInt(colorsData.size)
        else available[rng.nextInt(available.size)]
    }

    private fun buildChoices(correctIndex: Int): List<Int> {
        val others = colorsData.indices.filter { it != correctIndex }.shuffled(rng)
        return (listOf(correctIndex) + others.take(3)).shuffled(rng)
    }
}

class GameViewModelFactory(
    private val dataStore: DataStore<Preferences>,
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T = GameViewModel(dataStore) as T
}
