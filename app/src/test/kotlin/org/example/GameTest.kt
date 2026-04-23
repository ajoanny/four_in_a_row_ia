package org.example

import io.mockk.every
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

    @Test
    fun `status is DRAW when there is a draw`() {
        val analyzer = mockk<Analyzer>()
        every { analyzer.hasWinner() } returns false
        every { analyzer.isDraw() } returns true
        val game = Game(Grid(), analyzer)

        assertThat(game.status()).isEqualTo(Status.DRAW)
    }

    @Test
    fun `status is R when current player is R and there is a WIN`() {
        val grid = mockk<Grid>(relaxed = true)
        val analyzer = mockk<Analyzer>()
        every { analyzer.hasWinner() } returns true
        val game = Game(grid, analyzer)
        game.play(Column.C1) // Y plays, currentPlayer becomes R

        assertThat(game.status()).isEqualTo(Status.R)
    }

    @Test
    fun `status is Y when current player is Y and there is a WIN`() {
        val analyzer = mockk<Analyzer>()
        every { analyzer.hasWinner() } returns true
        val game = Game(Grid(), analyzer)

        assertThat(game.status()).isEqualTo(Status.Y)
    }

    @Test
    fun `status is ONGOING when game begins`() {
        val game = Game(Grid(), Analyzer(Grid()))

        assertThat(game.status()).isEqualTo(Status.ONGOING)
    }

    @Test
    fun `grid play is called with R and C2 when R plays on column 2`() {
        val grid = mockk<Grid>(relaxed = true)
        val game = Game(grid, Analyzer(Grid()))

        game.play(Column.C1) // Y plays first
        game.play(Column.C2) // R plays second

        verify { grid.play(Token.R, Column.C2) }
    }
}
