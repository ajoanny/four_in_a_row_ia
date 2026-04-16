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
}
