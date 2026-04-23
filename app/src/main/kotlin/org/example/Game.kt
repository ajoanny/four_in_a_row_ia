package org.example

class Game(private val grid: Grid, private val analyzer: Analyzer) {

    private var currentPlayer: Token = Token.Y

    fun player(): Token = currentPlayer

    fun status(): Status = if (analyzer.hasWinner()) Status.Y else Status.ONGOING

    fun play(column: Column) {
        grid.play(currentPlayer, column)
        currentPlayer = if (currentPlayer == Token.Y) Token.R else Token.Y
    }
}
