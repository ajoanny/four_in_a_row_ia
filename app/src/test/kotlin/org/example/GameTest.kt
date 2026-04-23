package org.example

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
}
