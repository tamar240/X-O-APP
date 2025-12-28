package com.example.xogame.models

data class GameUiState (
    val board: List<List<Char>> = List(3){ List(3){' '} },
    val currentPlayer:Char = 'X',
    val isGameOver: Boolean = false,
    val message: String = ""
)