package org.example

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.assertEquals

class GridTest {

    @Test
    fun `text returns an empty grid when no token has been played`() {
        val grid = Grid()

        val expected = """
            . . . . . . .
            . . . . . . .
            . . . . . . .
            . . . . . . .
            . . . . . . .
            . . . . . . .
        """.trimIndent()

        assertEquals(expected, grid.text())
    }

    @Test
    fun `text shows R at the bottom of the first column when R is played in column 1`() {
        val grid = Grid()
        grid.play('R', 1)
        grid.play('R', 1)
        grid.play('R', 1)
        grid.play('R', 1)
        grid.play('J', 1)
        grid.play('J', 2)

        val expected = """
            . . . . . . .
            J . . . . . .
            R . . . . . .
            R . . . . . .
            R . . . . . .
            R J . . . . .
        """.trimIndent()

        assertEquals(expected, grid.text())
    }
}
