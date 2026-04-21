package org.example

import org.assertj.core.api.Assertions.*
import org.junit.jupiter.api.Test

class GridTest {

    @Test
    fun `throw ColumnFilledException when a token is played on a filled column`() {
        val grid = Grid()

        repeat(6) { grid.play(Token.R, Column.C1) }

        assertThatThrownBy { grid.play(Token.Y, Column.C1) }
            .isInstanceOf(ColumnFilledException::class.java)
    }

    @Test
    fun `getCell returns Y at top of last column after playing five R then one Y`() {
        val grid = Grid()

        repeat(5) { grid.play(Token.R, Column.C7) }
        grid.play(Token.Y, Column.C7)

        assertThat(grid.getCell(Column.C7, Row.R1)).isEqualTo("Y")
    }

    @Test
    fun `getCell returns R at second row from bottom of second column after playing two R tokens`() {
        val grid = Grid()

        grid.play(Token.R, Column.C2)
        grid.play(Token.R, Column.C2)

        assertThat(grid.getCell(Column.C2, Row.R5)).isEqualTo("R")
    }

    @Test
    fun `getCell returns Y at top of first column after playing six Y tokens`() {
        val grid = Grid()

        repeat(6) { grid.play(Token.Y, Column.C1) }

        assertThat(grid.getCell(Column.C1, Row.R1)).isEqualTo("Y")
    }

    @Test
    fun `getCell returns Y at second row from bottom of first column after playing R then Y`() {
        val grid = Grid()

        grid.play(Token.R, Column.C1)
        grid.play(Token.Y, Column.C1)

        assertThat(grid.getCell(Column.C1, Row.R5)).isEqualTo("Y")
    }

    @Test
    fun `getCell returns Y at bottom of first column after playing Y`() {
        val grid = Grid()

        grid.play(Token.Y, Column.C1)

        assertThat(grid.getCell(Column.C1, Row.R6)).isEqualTo("Y")
    }

    @Test
    fun `getCell returns R at bottom of first column after playing R`() {
        val grid = Grid()

        grid.play(Token.R, Column.C1)

        assertThat(grid.getCell(Column.C1, Row.R6)).isEqualTo("R")
    }

    @Test
    fun `getCell returns dot when grid is empty`() {
        val grid = Grid()

        assertThat(grid.getCell(Column.C1, Row.R1)).isEqualTo(".")
    }

    @Test
    fun `return empty grid text when grid is empty`() {
        val grid = Grid()

        val expected = """
            . . . . . . .
            . . . . . . .
            . . . . . . .
            . . . . . . .
            . . . . . . .
            . . . . . . .
        """.trimIndent()

        assertThat(grid.text()).isEqualTo(expected)
    }

    @Test
    fun `text shows two R tokens stacked on four Y tokens in last column`() {
        val grid = Grid()

        repeat(4) { grid.play(Token.Y, Column.C7) }
        repeat(2) { grid.play(Token.R, Column.C7) }

        val expected = """
            . . . . . . R
            . . . . . . R
            . . . . . . Y
            . . . . . . Y
            . . . . . . Y
            . . . . . . Y
        """.trimIndent()

        assertThat(grid.text()).isEqualTo(expected)
    }

    @Test
    fun `text shows Y token stacked on two R tokens in second column`() {
        val grid = Grid()

        grid.play(Token.R, Column.C2)
        grid.play(Token.R, Column.C2)
        grid.play(Token.Y, Column.C2)

        val expected = """
            . . . . . . .
            . . . . . . .
            . . . . . . .
            . Y . . . . .
            . R . . . . .
            . R . . . . .
        """.trimIndent()

        assertThat(grid.text()).isEqualTo(expected)
    }

    @Test
    fun `text shows three Y tokens stacked on three R tokens in first column`() {
        val grid = Grid()

        repeat(3) { grid.play(Token.R, Column.C1) }
        repeat(3) { grid.play(Token.Y, Column.C1) }

        val expected = """
            Y . . . . . .
            Y . . . . . .
            Y . . . . . .
            R . . . . . .
            R . . . . . .
            R . . . . . .
        """.trimIndent()

        assertThat(grid.text()).isEqualTo(expected)
    }

    @Test
    fun `text shows first column filled with R tokens after playing six times`() {
        val grid = Grid()

        repeat(6) { grid.play(Token.R, Column.C1) }

        val expected = """
            R . . . . . .
            R . . . . . .
            R . . . . . .
            R . . . . . .
            R . . . . . .
            R . . . . . .
        """.trimIndent()

        assertThat(grid.text()).isEqualTo(expected)
    }

    @Test
    fun `text shows two R tokens stacked at bottom of first column after playing twice`() {
        val grid = Grid()

        grid.play(Token.R, Column.C1)
        grid.play(Token.R, Column.C1)

        val expected = """
            . . . . . . .
            . . . . . . .
            . . . . . . .
            . . . . . . .
            R . . . . . .
            R . . . . . .
        """.trimIndent()

        assertThat(grid.text()).isEqualTo(expected)
    }

    @Test
    fun `text shows Y token at bottom of first column after playing`() {
        val grid = Grid()

        grid.play(Token.Y, Column.C1)

        val expected = """
            . . . . . . .
            . . . . . . .
            . . . . . . .
            . . . . . . .
            . . . . . . .
            Y . . . . . .
        """.trimIndent()

        assertThat(grid.text()).isEqualTo(expected)
    }

    @Test
    fun `text shows R token at bottom of first column after playing`() {
        val grid = Grid()

        grid.play(Token.R, Column.C1)

        val expected = """
            . . . . . . .
            . . . . . . .
            . . . . . . .
            . . . . . . .
            . . . . . . .
            R . . . . . .
        """.trimIndent()

        assertThat(grid.text()).isEqualTo(expected)
    }
}
