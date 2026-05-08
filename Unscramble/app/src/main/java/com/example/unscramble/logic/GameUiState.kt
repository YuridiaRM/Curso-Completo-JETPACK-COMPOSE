package com.example.unscramble.logic

data class GameUiState(
    val currentScrambledWord: String = "",
    val score: Int = 0,
    val currentWordCount: Int = 1,
    val isGameOver: Boolean = false
)