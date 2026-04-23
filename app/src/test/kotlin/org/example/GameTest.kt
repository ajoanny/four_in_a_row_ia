package org.example

import org.assertj.core.api.Assertions.*
import org.junit.jupiter.api.Test

class GameTest {

    @Test
    fun `player returns Y when game starts`() {
        val game = Game(Grid(), Analyzer(Grid()))

        assertThat(game.player()).isEqualTo(Token.Y)
    }
}
