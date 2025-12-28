package com.example.xogame.ui

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.xogame.models.GameUiState
import com.example.xogame.ui.theme.BaseGameColor
import com.example.xogame.ui.theme.Dimens
import com.example.xogame.ui.theme.HighlightGameColor
import com.example.xogame.ui.theme.PlayerOColor
import com.example.xogame.ui.theme.PlayerXColor
import com.example.xogame.ui.theme.SecondaryGameColor
import com.example.xogame.ui.theme.Strings
import com.example.xogame.viewModel.GameViewModel


@Composable
fun GameScreen(viewModel: GameViewModel = viewModel()) {
    val state = viewModel.uiState

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(Dimens.ScreenPadding),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        GameHeader(state)
        Spacer(modifier = Modifier.height(Dimens.SpaceLarge))
        GameBoard(state.board, onCellClick = { row, col -> viewModel.onCellClick(row, col) })
        Spacer(modifier = Modifier.height(Dimens.SpaceMedium))


        if (state.message.isNotEmpty())
            ShowMessage(state.message)

        if (state.isGameOver) {
            Spacer(modifier = Modifier.height(Dimens.SpaceMedium))
            RestartButton { viewModel.restart() }
        }
    }
}

@Composable
fun GameHeader(state: GameUiState) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = Strings.GameTitle,
            fontSize = Dimens.TitleTextSize,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(Dimens.SpaceSmall))
        if(!state.isGameOver){
            Text(
                "${Strings.CurrentPlayer} ${state.currentPlayer}",
                fontSize = Dimens.PlayerTextSize,
                color = HighlightGameColor
            )
        }
    }
}

@Composable
fun GameBoard(
    board: List<List<Char>>,
    onCellClick: (row: Int, col: Int) -> Unit
) {
    Column (
        modifier = Modifier
            .border(Dimens.BoardBorder, BaseGameColor)
            .padding(Dimens.BoardPadding)
    ){
        repeat(3) { row ->
            Row {
                repeat(3) { col ->
                    GameCell(
                        board[row][col],
                        { onCellClick(row, col) }
                    )
                }
            }
        }
    }

}

fun playerColor(value: Char)=
    when(value){
        'X'->PlayerXColor
        'O'->PlayerOColor
        else -> BaseGameColor
    }

@Composable
fun GameCell(
    value: Char,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(Dimens.CellSize)
            .border(Dimens.CellBorder, Color.Black)
            .clickable(enabled = value == ' ') { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "$value",
            fontSize = Dimens.CellTextSize,
            fontWeight = FontWeight.Bold,
            color = playerColor(value)
        )
    }
}

@Composable
fun ShowMessage(message: String) {
    Text(
        text = message,
        fontWeight = FontWeight.Bold,
        fontSize = Dimens.MessageTextSize,
        color = HighlightGameColor
    )
}

@Composable
fun RestartButton(
    onClick: () -> Unit
) {
    Spacer(modifier = Modifier.height(Dimens.SpaceMedium))
    Button(
        onClick = { onClick() },
        colors = ButtonDefaults.buttonColors(
            containerColor = SecondaryGameColor,
            contentColor = BaseGameColor
        )
    ) {
        Text("${Strings.Restart}")
    }
}


