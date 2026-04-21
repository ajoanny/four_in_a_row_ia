package org.example

import org.assertj.core.api.Assertions.*
import org.junit.jupiter.api.Test

class AnalyzerTest {

    @Test
    fun `return no winner when grid is empty`() {
        val grid = Grid()
        val analyzer = Analyzer(grid)

        assertThat(analyzer.hasWinner()).isFalse()
    }

    @Test
    fun `return has winner when four Y tokens are aligned at the beginning of the first row`() {
        val grid = Grid()
        val analyzer = Analyzer(grid)

        grid.play(Token.Y, Column.C1)
        grid.play(Token.Y, Column.C2)
        grid.play(Token.Y, Column.C3)
        grid.play(Token.Y, Column.C4)

        assertThat(analyzer.hasWinner()).isTrue()
    }

    @Test
    fun `return no winner when only three R tokens are aligned at the beginning of the first row`() {
        val grid = Grid()
        val analyzer = Analyzer(grid)

        grid.play(Token.R, Column.C1)
        grid.play(Token.R, Column.C2)
        grid.play(Token.R, Column.C3)

        assertThat(analyzer.hasWinner()).isFalse()
    }

    @Test
    fun `return has winner when four R tokens are aligned in the first row starting from the second column`() {
        val grid = Grid()
        val analyzer = Analyzer(grid)

        grid.play(Token.R, Column.C2)
        grid.play(Token.R, Column.C3)
        grid.play(Token.R, Column.C4)
        grid.play(Token.R, Column.C5)

        assertThat(analyzer.hasWinner()).isTrue()
    }

    @Test
    fun `return has winner when four identical tokens are aligned on the second row`() {
        val grid = Grid()
        val analyzer = Analyzer(grid)

        grid.play(Token.R, Column.C1)
        grid.play(Token.Y, Column.C2)
        grid.play(Token.R, Column.C3)
        grid.play(Token.Y, Column.C4)

        grid.play(Token.Y, Column.C1)
        grid.play(Token.Y, Column.C2)
        grid.play(Token.Y, Column.C3)
        grid.play(Token.Y, Column.C4)

        assertThat(analyzer.hasWinner()).isTrue()
    }

    @Test
    fun `return has winner when four Y tokens are aligned at the end of the top row`() {
        val grid = Grid()
        val analyzer = Analyzer(grid)

        // Fill C4 bottom to top: R,Y,R,Y,R,Y
        grid.play(Token.R, Column.C4); grid.play(Token.Y, Column.C4)
        grid.play(Token.R, Column.C4); grid.play(Token.Y, Column.C4)
        grid.play(Token.R, Column.C4); grid.play(Token.Y, Column.C4)

        // Fill C5 bottom to top: Y,R,Y,R,Y,Y
        grid.play(Token.Y, Column.C5); grid.play(Token.R, Column.C5)
        grid.play(Token.Y, Column.C5); grid.play(Token.R, Column.C5)
        grid.play(Token.Y, Column.C5); grid.play(Token.Y, Column.C5)

        // Fill C6 bottom to top: R,Y,R,Y,R,Y
        grid.play(Token.R, Column.C6); grid.play(Token.Y, Column.C6)
        grid.play(Token.R, Column.C6); grid.play(Token.Y, Column.C6)
        grid.play(Token.R, Column.C6); grid.play(Token.Y, Column.C6)

        // Fill C7 bottom to top: Y,R,Y,R,Y,Y
        grid.play(Token.Y, Column.C7); grid.play(Token.R, Column.C7)
        grid.play(Token.Y, Column.C7); grid.play(Token.R, Column.C7)
        grid.play(Token.Y, Column.C7); grid.play(Token.Y, Column.C7)

        assertThat(analyzer.hasWinner()).isTrue()
    }

    @Test
    fun `return no winner when R token is at the bottom of the fourth column and three Y tokens follow`() {
        val grid = Grid()
        val analyzer = Analyzer(grid)

        grid.play(Token.R, Column.C4)
        grid.play(Token.Y, Column.C5)
        grid.play(Token.Y, Column.C6)
        grid.play(Token.Y, Column.C7)

        assertThat(analyzer.hasWinner()).isFalse()
    }
}
