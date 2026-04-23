package org.example

class Game(private val grid: Grid, private val analyzer: Analyzer) {

    private var currentPlayer: Token = Token.Y

    fun player(): Token = currentPlayer

    fun play(column: Column) {
        currentPlayer = Token.R
    }
}
