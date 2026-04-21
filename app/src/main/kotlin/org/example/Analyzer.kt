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
        return listOf(1, 2).any { startRow ->
            val maxOffset = Row.entries.size - startRow - 4
            (0..maxOffset).any { offset ->
                println("Checking diagonal at $offset, ${startRow + offset}")
                println(grid.text())
                hasDescendingDiagonalWinnerAt(offset, startRow + offset)
            }
        }

    }

    private fun hasDescendingDiagonalWinnerAt(colIndex: Int, rowIndex: Int): Boolean {
        val token = grid.getCell(Column.entries[colIndex], Row.entries[rowIndex])
        return token != Grid.EMPTY_CELL &&
            (1..3).all {
                println("${Column.entries[colIndex + it]}, ${Row.entries[rowIndex + it]}")
                grid.getCell(Column.entries[colIndex + it], Row.entries[rowIndex + it]
                ) == token }
    }
}
