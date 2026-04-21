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
}
