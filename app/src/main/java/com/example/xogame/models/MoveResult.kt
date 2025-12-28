package com.example.xogame.models

data class MoveResult (
    val isMoveDone: Boolean,
    val isWin: Boolean,
    val isBoardFull: Boolean
)