package org.example

class Game(private val grid: Grid, private val analyzer: Analyzer) {

    fun player(): Token = Token.Y

    fun play(column: Column) {}
}
