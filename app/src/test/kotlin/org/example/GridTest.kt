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
        grid.play(Token.R, Column.ONE)

        val expected = """
            . . . . . . .
            . . . . . . .
            . . . . . . .
            . . . . . . .
            . . . . . . .
            R . . . . . .
        """.trimIndent()

        assertEquals(expected, grid.text())
    }

    @Test
    fun `text shows Y at the bottom of the first column when Y is played in column 1`() {
        val grid = Grid()
        grid.play(Token.Y, Column.ONE)

        val expected = """
            . . . . . . .
            . . . . . . .
            . . . . . . .
            . . . . . . .
            . . . . . . .
            Y . . . . . .
        """.trimIndent()

        assertEquals(expected, grid.text())
    }

    @Test
    fun `text shows R at the two bottom cells of the first column when R is played twice in column 1`() {
        val grid = Grid()
        grid.play(Token.R, Column.ONE)
        grid.play(Token.R, Column.ONE)

        val expected = """
            . . . . . . .
            . . . . . . .
            . . . . . . .
            . . . . . . .
            R . . . . . .
            R . . . . . .
        """.trimIndent()

        assertEquals(expected, grid.text())
    }

    @Test
    fun `text shows first column filled with 2 R at bottom and 4 Y above when played in that order in column 1`() {
        val grid = Grid()
        grid.play(Token.R, Column.ONE)
        grid.play(Token.R, Column.ONE)
        grid.play(Token.Y, Column.ONE)
        grid.play(Token.Y, Column.ONE)
        grid.play(Token.Y, Column.ONE)
        grid.play(Token.Y, Column.ONE)

        val expected = """
          Y . . . . . .
          Y . . . . . .
          Y . . . . . .
          Y . . . . . .
          R . . . . . .
          R . . . . . .
      """.trimIndent()

        assertEquals(expected, grid.text())
    }

    @Test
    fun `text shows second column filled with Y when 6 Y tokens are played in column 2`() {
        val grid = Grid()
        repeat(6) { grid.play(Token.Y, Column.TWO) }

        val expected = """
            . Y . . . . .
            . Y . . . . .
            . Y . . . . .
            . Y . . . . .
            . Y . . . . .
            . Y . . . . .
        """.trimIndent()

        assertEquals(expected, grid.text())
    }

    @Test
    fun `text shows last column filled with R when 6 R tokens are played in column 7`() {
        val grid = Grid()
        repeat(6) { grid.play(Token.R, Column.SEVEN) }

        val expected = """
            . . . . . . R
            . . . . . . R
            . . . . . . R
            . . . . . . R
            . . . . . . R
            . . . . . . R
        """.trimIndent()

        assertEquals(expected, grid.text())
    }
}
