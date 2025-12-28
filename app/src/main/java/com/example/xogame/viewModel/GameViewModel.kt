package com.example.xogame.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.xogame.logic.GameLogic
import com.example.xogame.models.GameUiState
import com.example.xogame.models.MoveResult

class GameViewModel : ViewModel() {

    private var gameLogic = GameLogic()
    var uiState by mutableStateOf(GameUiState())
        private set

    fun onCellClick(row: Int, col: Int) {

        if (uiState.isGameOver)
            return

        val moveResult: MoveResult = gameLogic.makeMove(row, col)

        if (!moveResult.isMoveDone)
            return

        var isGameOver = false
        var message = ""

        if (moveResult.isWin || moveResult.isBoardFull) {
            if (moveResult.isWin)
                message = "${uiState.currentPlayer} You won! You did it!!!"
            else
                message = "Oops, the game is over without winners\n" +
                        "Maybe try again..."
            isGameOver = true
        }

        uiState  = uiState.copy(
            board = gameLogic.getBoardSnapshot(),
            currentPlayer = gameLogic.currentPlayer,
            isGameOver = isGameOver,
            message = message
        )

    }

    fun restart(){
        gameLogic = GameLogic()
        uiState = GameUiState(
            board = gameLogic.getBoardSnapshot(),
            currentPlayer = gameLogic.currentPlayer,
            isGameOver = false,
            message = ""
        )
    }
}