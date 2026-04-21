package org.example

class Analyzer(private val grid: Grid) {

    fun hasWinner(): Boolean {
        return grid.getCell(Column.C4, Row.R6) != Grid.EMPTY_CELL
    }
}
