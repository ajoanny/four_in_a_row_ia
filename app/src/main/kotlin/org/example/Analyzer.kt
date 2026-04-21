package org.example

class Analyzer(private val grid: Grid) {

    fun hasWinner(): Boolean {
        return listOf(Column.C1, Column.C2, Column.C3, Column.C4)
            .all { grid.getCell(it, Row.R6) != Grid.EMPTY_CELL }
    }
}
