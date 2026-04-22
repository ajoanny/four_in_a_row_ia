package org.example

class Analyzer(private val grid: Grid) {

    fun hasWinner(): Boolean {
        return hasHorizontalWinner() || hasVerticalWinner() || hasDescendingDiagonalWinner()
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
        return Column.entries.any { hasVerticalWinnerInColumn(it) }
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

    private fun hasDescendingDiagonalWinner(): Boolean {
        val diagonals = listOf(Pair(0, 0), Pair(0, 1), Pair(0, 2), Pair(1, 0), Pair(2, 0), Pair(3, 0))
        return diagonals.any { (startCol, startRow) ->
            val maxOffset = minOf(Row.entries.size - startRow - 4, Column.entries.size - startCol - 4)
            (0..maxOffset).any { offset ->
                hasDescendingDiagonalWinnerAt(startCol + offset, startRow + offset)
            }
        }
    }

    private fun hasDescendingDiagonalWinnerAt(colIndex: Int, rowIndex: Int): Boolean {
        val token = grid.getCell(Column.entries[colIndex], Row.entries[rowIndex])
        return token != Grid.EMPTY_CELL &&
            (1..3).all { grid.getCell(Column.entries[colIndex + it], Row.entries[rowIndex + it]) == token }
    }
}
