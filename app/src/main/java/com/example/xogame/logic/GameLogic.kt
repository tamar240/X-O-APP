package com.example.xogame.logic

import com.example.xogame.models.MoveResult

class GameLogic {
    private var board: Array<Array<Char>> = Array(3) { Array(3) { ' ' } }

    var currentPlayer: Char = 'X'
        private set

    fun getBoardSnapshot(): List<List<Char>> =
        board.map{ row -> row.toList()}

    fun makeMove(row: Int, col: Int): MoveResult {

        if (!isAvailablePlace(row, col))
            return MoveResult(false,false,false)

        placeCurrentPlayer(row, col)
        val isBoardFull = isBoardFull()

        if(checkIfCurrentPlayerWin(row,col))
            return MoveResult(true,true,isBoardFull)

        switchTurn()

        return MoveResult(true,false,isBoardFull)
    }

    private fun isAvailablePlace(row: Int, col: Int): Boolean = board[row][col] == ' '
    private fun placeCurrentPlayer(row: Int, col: Int) {board[row][col] = currentPlayer }
    private fun switchTurn() {
        currentPlayer = if (currentPlayer == 'X') 'O' else 'X'
    }

    private fun checkIfCurrentPlayerWin(row: Int, col: Int): Boolean {
        if ((0..2).all { board[row][it] == currentPlayer } ||
            (0..2).all { board[it][col] == currentPlayer } ||
            row == col && (0..2).all { board[it][it] == currentPlayer } ||
            (row + col == 2 && (0..2).all { board[it][2 - it] == currentPlayer })
        )
            return true
        return false
    }

    private fun isBoardFull() : Boolean = board.all { row -> row.all{ col -> col != ' '} }

}