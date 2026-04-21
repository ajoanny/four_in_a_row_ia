package org.example

class Analyzer(private val grid: Grid) {

    fun hasWinner(): Boolean {
        for (startCol in 0..3) {
            val token = grid.getCell(Column.entries[startCol], Row.R6)
            if (token != Grid.EMPTY_CELL &&
                (1..3).all { grid.getCell(Column.entries[startCol + it], Row.R6) == token })
                return true
        }
        return false
    }
}
