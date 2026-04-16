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
}
