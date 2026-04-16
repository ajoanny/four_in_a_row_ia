package org.example

class Grid {
    private val cells = Array(6) { Array(7) { '.' } }

    fun play(token: Char, column: Int) {
        for (row in 5 downTo 0) {
            if (cells[row][column - 1] == '.') {
                cells[row][column - 1] = token
                return
            }
        }
    }

    fun text(): String {
        return cells.joinToString("\n") { row -> row.joinToString(" ") }
    }
}