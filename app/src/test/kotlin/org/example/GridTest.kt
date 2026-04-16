package org.example

import org.assertj.core.api.Assertions.*
import org.junit.jupiter.api.Test

class GridTest {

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

        repeat(4) { grid.play('Y', 6) }
        repeat(2) { grid.play('R', 6) }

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

        grid.play('R', 1)
        grid.play('R', 1)
        grid.play('Y', 1)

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

        repeat(3) { grid.play('R', 0) }
        repeat(3) { grid.play('Y', 0) }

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

        repeat(6) { grid.play('R', 0) }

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

        grid.play('R', 0)
        grid.play('R', 0)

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

        grid.play('Y', 0)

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

        grid.play('R', 0)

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
