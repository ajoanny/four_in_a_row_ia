package org.example

class Analyzer(private val grid: Grid) {

    fun hasWinner(): Boolean {
        for (row in listOf(Row.R6, Row.R5)) {
            for (startCol in 0..3) {
                val token = grid.getCell(Column.entries[startCol], row)
                if (token != Grid.EMPTY_CELL &&
                    (1..3).all { grid.getCell(Column.entries[startCol + it], row) == token })
                    return true
            }
        }
        return false
    }
}
