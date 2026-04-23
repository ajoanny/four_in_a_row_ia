package org.example

import io.mockk.mockk
import io.mockk.verify
import org.assertj.core.api.Assertions.*
import org.junit.jupiter.api.Test

class GameTest {

    @Test
    fun `player returns Y when game starts`() {
        val game = Game(Grid(), Analyzer(Grid()))

        assertThat(game.player()).isEqualTo(Token.Y)
    }

    @Test
    fun `player returns R after first player has played`() {
        val game = Game(Grid(), Analyzer(Grid()))

        game.play(Column.C1)

        assertThat(game.player()).isEqualTo(Token.R)
    }

    @Test
    fun `player returns Y after both players have played`() {
        val game = Game(Grid(), Analyzer(Grid()))

        game.play(Column.C1)
        game.play(Column.C2)

        assertThat(game.player()).isEqualTo(Token.Y)
    }

    @Test
    fun `player returns R after Y R Y have played`() {
        val game = Game(Grid(), Analyzer(Grid()))

        game.play(Column.C1)
        game.play(Column.C2)
        game.play(Column.C3)

        assertThat(game.player()).isEqualTo(Token.R)
    }

    @Test
    fun `grid play is called with C1 and Y when Y plays on column 1`() {
        val grid = mockk<Grid>(relaxed = true)
        val game = Game(grid, Analyzer(Grid()))

        game.play(Column.C1)

        verify { grid.play(Token.Y, Column.C1) }
    }
}
