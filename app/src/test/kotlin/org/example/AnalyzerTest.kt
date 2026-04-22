package org.example

import org.assertj.core.api.Assertions.*
import org.junit.jupiter.api.Test

fun Grid.setup(text: String) {
    val lines = text.trimIndent().trim().lines()
    for (col in 0 until 7) {
        for (row in lines.indices.reversed()) {
            when (lines[row][col]) {
                'R' -> play(Token.R, Column.entries[col])
                'Y' -> play(Token.Y, Column.entries[col])
            }
        }
    }
}

class AnalyzerTest {

    @Test
    fun `return no winner when grid is empty`() {
        val grid = Grid()
        val analyzer = Analyzer(grid)

        assertThat(analyzer.hasWinner()).isFalse()
    }

    @Test
    fun `return has winner when four Y tokens are aligned at the beginning of the first row`() {
        val grid = Grid().apply { setup("""
            .......
            .......
            .......
            .......
            .......
            YYYY...
        """) }

        assertThat(Analyzer(grid).hasWinner()).isTrue()
    }

    @Test
    fun `return no winner when only three R tokens are aligned at the beginning of the first row`() {
        val grid = Grid().apply { setup("""
            .......
            .......
            .......
            .......
            .......
            RRR....
        """) }

        assertThat(Analyzer(grid).hasWinner()).isFalse()
    }

    @Test
    fun `return has winner when four R tokens are aligned in the first row starting from the second column`() {
        val grid = Grid().apply { setup("""
            .......
            .......
            .......
            .......
            .......
            .RRRR..
        """) }

        assertThat(Analyzer(grid).hasWinner()).isTrue()
    }

    @Test
    fun `return has winner when four identical tokens are aligned on the second row`() {
        val grid = Grid().apply { setup("""
            .......
            .......
            .......
            .......
            YYYY...
            RYRY...
        """) }

        assertThat(Analyzer(grid).hasWinner()).isTrue()
    }

    @Test
    fun `return has winner when four Y tokens are aligned at the end of the top row`() {
        val grid = Grid().apply { setup("""
            ...YYYY
            ...RYRY
            ...YRYR
            ...RYRY
            ...YRYR
            ...RYRY
        """) }

        assertThat(Analyzer(grid).hasWinner()).isTrue()
    }

    @Test
    fun `return no winner when R token is at the bottom of the fourth column and three Y tokens follow`() {
        val grid = Grid().apply { setup("""
            .......
            .......
            .......
            .......
            .......
            ...RYYY
        """) }

        assertThat(Analyzer(grid).hasWinner()).isFalse()
    }

    @Test
    fun `return no winner when one Y token then three R tokens are stacked in the first column`() {
        val grid = Grid().apply { setup("""
            .......
            .......
            R......
            R......
            R......
            Y......
        """) }

        assertThat(Analyzer(grid).hasWinner()).isFalse()
    }

    @Test
    fun `return has winner when one R token followed by four Y tokens are stacked in the second column`() {
        val grid = Grid().apply { setup("""
            .......
            .Y.....
            .Y.....
            .Y.....
            .Y.....
            .R.....
        """) }

        assertThat(Analyzer(grid).hasWinner()).isTrue()
    }

    @Test
    fun `return has winner when two Y tokens and four R tokens are stacked over in the last column`() {
        val grid = Grid().apply { setup("""
            ......R
            ......R
            ......R
            ......R
            ......Y
            ......Y
        """) }

        assertThat(Analyzer(grid).hasWinner()).isTrue()
    }

    @Test
    fun `return has winner when two Y tokens and four R tokens are stacked over in the first column`() {
        val grid = Grid().apply { setup("""
            R......
            R......
            R......
            R......
            Y......
            Y......
        """) }

        assertThat(Analyzer(grid).hasWinner()).isTrue()
    }

    @Test
    fun `return has winner when four R tokens are vertically aligned in the first column`() {
        val grid = Grid().apply { setup("""
            .......
            .......
            R......
            R......
            R......
            R......
        """) }

        assertThat(Analyzer(grid).hasWinner()).isTrue()
    }

    @Test
    fun `return has winner when four R tokens are aligned on descending diagonal starting from first column fourth row from bottom`() {
        val grid = Grid().apply { setup("""
            .......
            .......
            R......
            YR.....
            YYR....
            YYYR...
        """) }

        assertThat(Analyzer(grid).hasWinner()).isTrue()
    }

    @Test
    fun `return no winner when four tokens on descending diagonal starting from first column fourth row from bottom are not identical`() {
        val grid = Grid().apply { setup("""
            .......
            .......
            R......
            YY.....
            YYR....
            YYYR...
        """) }

        assertThat(Analyzer(grid).hasWinner()).isFalse()
    }

    @Test
    fun `return has winner when four R tokens are aligned on descending diagonal starting from first column fifth row from bottom`() {
        val grid = Grid().apply { setup("""
            .......
            R......
            YR.....
            YYR....
            YYYR...
            RYYR...
        """) }

        assertThat(Analyzer(grid).hasWinner()).isTrue()
    }

    @Test
    fun `return has winner when four R tokens are aligned at the end of descending diagonal starting from first column fifth row from bottom`() {
        val grid = Grid().apply { setup("""
            .......
            .......
            .R.....
            .YR....
            .YYR...
            .YYYR..
        """) }

        assertThat(Analyzer(grid).hasWinner()).isTrue()
    }

    @Test
    fun `return has winner when four R tokens are aligned on descending diagonal starting from first column first row`() {
        val grid = Grid().apply { setup("""
            R......
            YR.....
            YYR....
            YYYR...
            RYYR...
            YRYR...
        """) }

        assertThat(Analyzer(grid).hasWinner()).isTrue()
    }

    @Test
    fun `return has winner when four R tokens are aligned on descending diagonal starting from second column first row`() {
        val grid = Grid().apply { setup("""
            .R.....
            .YR....
            .YYR...
            .YYYR..
            .RYYR..
            .YRYR..
        """) }

        assertThat(Analyzer(grid).hasWinner()).isTrue()
    }
    @Test
    fun `return has winner when four R tokens are aligned at the bottom of descending diagonal starting from third column first row`() {
        val grid = Grid().apply { setup("""
            .......
            ...R...
            ...YR..
            ...YYR.
            ...RYYR
            ...YYYR
        """) }

        assertThat(Analyzer(grid).hasWinner()).isTrue()
    }

    @Test
    fun `return has winner when four R tokens are aligned on descending diagonal starting from fourth column first row`() {
        val grid = Grid().apply { setup("""
            ...R...
            ...YR..
            ...YRR.
            ...YYYR
            ...RRYY
            ...YYYR
        """) }

        assertThat(Analyzer(grid).hasWinner()).isTrue()
    }

    @Test
    fun `return has winner when four R tokens are aligned on ascending diagonal starting from first column fourth row`() {
        val grid = Grid().apply { setup("""
            ...R...
            ..RR...
            .RYR...
            RYYY...
            YYRR...
            YYYR...
        """) }

        assertThat(Analyzer(grid).hasWinner()).isTrue()
    }

    @Test
    fun `return no winner when four tokens on ascending diagonal starting from first column fourth row are not identical`() {
        val grid = Grid().apply { setup("""
            ...R...
            ..RY...
            .RYR...
            YYYR...
            RYRR...
            RRYY...
        """) }

        assertThat(Analyzer(grid).hasWinner()).isFalse()
    }

    @Test
    fun `return has winner when four R tokens are aligned at the beginning of ascending diagonal starting from first column fifth row`() {
        val grid = Grid().apply { setup("""
            .......
            ...R...
            ..RR...
            .RYY...
            RYYY...
            YYYR.1..
        """) }

        assertThat(Analyzer(grid).hasWinner()).isTrue()
    }

    @Test
    fun `return has winner when four R tokens are aligned at the end of ascending diagonal starting from first column fifth row`() {
        val grid = Grid().apply { setup("""
            ....R..
            ...RY..
            ..RRY..
            .RYRY..
            .YYYR..
            .YYRR..
        """) }

        assertThat(Analyzer(grid).hasWinner()).isTrue()
    }

    @Test
    fun `return has winner when four R tokens are aligned in ascending diagonal starting from first column sixth row`() {
        val grid = Grid().apply { setup("""
            .......
            ....R..
            ...RR..
            ..RYY..
            .RYYY..
            .YYYR..
        """) }

        assertThat(Analyzer(grid).hasWinner()).isTrue()
    }

    @Test
    fun `return has winner when four R tokens are aligned in ascending diagonal starting from second column sixth row`() {
        val grid = Grid().apply { setup("""
            .......
            .......
            ....R..
            ...RY..
            ..RYY..
            .RYYY..
        """) }

        assertThat(Analyzer(grid).hasWinner()).isTrue()
    }

    @Test
    fun `return is not a draw when grid is empty`() {
        val grid = Grid()

        assertThat(Analyzer(grid).isDraw()).isFalse()
    }

    @Test
    fun `return has winner when four R tokens are aligned in ascending diagonal starting from fourth column sixth row`() {
        val grid = Grid().apply { setup("""
            .......
            .......
            ......R
            .....RY
            ....RYY
            ...RYYY
        """) }

        assertThat(Analyzer(grid).hasWinner()).isTrue()
    }

    @Test
    fun `return is not a draw when game is ongoing with no winner`() {
        val grid = Grid().apply { setup("""
            R......
            Y......
            R......
            Y......
            R......
            Y......
        """) }

        assertThat(Analyzer(grid).isDraw()).isFalse()
    }

    @Test
    fun `return is a draw when grid is filled and there is no winner`() {
        val grid = Grid().apply { setup("""
            RRYYRRY
            YYRRYYR
            RRYYRRY
            YYRRYYR
            RRYYRRY
            YYRRYYR
        """) }

        assertThat(Analyzer(grid).isDraw()).isTrue()
    }
}
