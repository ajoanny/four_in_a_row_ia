package org.example

class FourInARow(private val game: Game, private val grid: Grid, private val input: Input, private val output: Output) {
    fun play() {
        while (game.status() == Status.ONGOING) {
            output.print("Player: ${game.player()}")
            output.print(grid.text())
            game.play(input.get())
        }
        output.print("${game.status()}")
    }
}
