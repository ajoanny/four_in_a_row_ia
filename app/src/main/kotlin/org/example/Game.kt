package org.example

class Game(private val grid: Grid, private val analyzer: Analyzer) {

    private var currentPlayer: Token = Token.Y

    fun player(): Token = currentPlayer

    fun status(): Status = when {
        analyzer.hasWinner() && currentPlayer == Token.R -> Status.R
        analyzer.hasWinner() -> Status.Y
        analyzer.isDraw() -> Status.DRAW
        else -> Status.ONGOING
    }

    fun play(column: Column) {
        grid.play(currentPlayer, column)
        currentPlayer = if (currentPlayer == Token.Y) Token.R else Token.Y
    }
}
