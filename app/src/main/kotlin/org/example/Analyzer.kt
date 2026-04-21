package org.example

class Analyzer(private val grid: Grid) {

    fun hasWinner(): Boolean {
        return hasHorizontalWinner() || hasVerticalWinner()
    }

    private fun hasHorizontalWinner(): Boolean {
        for (row in Row.entries) {
            for (startCol in 0..3) {
                val token = grid.getCell(Column.entries[startCol], row)
                if (token != Grid.EMPTY_CELL &&
                    (1..3).all { grid.getCell(Column.entries[startCol + it], row) == token })
                    return true
            }
        }
        return false
    }

    private fun hasVerticalWinner(): Boolean {
        return hasVerticalWinnerInColumn(Column.C1) || hasVerticalWinnerInColumn(Column.C2)
    }

    private fun hasVerticalWinnerInColumn(col: Column): Boolean {
        for (startRow in 0..2) {
            val token = grid.getCell(col, Row.entries[startRow])
            if (token != Grid.EMPTY_CELL &&
                (1..3).all { grid.getCell(col, Row.entries[startRow + it]) == token })
                return true
        }
        return false
    }
}
