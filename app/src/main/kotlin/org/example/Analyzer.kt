package org.example

class Analyzer(private val grid: Grid) {

    fun hasWinner(): Boolean = lines().any { hasFourConsecutive(it) } || hasAscendingDiagonalWinner()

    private fun lines(): List<List<String>> = rows() + columns() + descendingDiagonals()

    private fun rows(): List<List<String>> =
        Row.entries.map { row -> Column.entries.map { col -> grid.getCell(col, row) } }

    private fun columns(): List<List<String>> =
        Column.entries.map { col -> Row.entries.map { row -> grid.getCell(col, row) } }

    private fun descendingDiagonals(): List<List<String>> {
        val seeds = listOf(Pair(0, 0), Pair(0, 1), Pair(0, 2), Pair(1, 0), Pair(2, 0), Pair(3, 0))
        return seeds.map { (startCol, startRow) ->
            val length = minOf(Row.entries.size - startRow, Column.entries.size - startCol)
            (0 until length).map { offset ->
                grid.getCell(Column.entries[startCol + offset], Row.entries[startRow + offset])
            }
        }
    }

    private fun hasAscendingDiagonalWinner(): Boolean {
        val lineL4 = listOf(
            grid.getCell(Column.C1, Row.R4),
            grid.getCell(Column.C2, Row.R3),
            grid.getCell(Column.C3, Row.R2),
            grid.getCell(Column.C4, Row.R1)
        )
        val lineL5 = listOf(
            grid.getCell(Column.C1, Row.R5),
            grid.getCell(Column.C2, Row.R4),
            grid.getCell(Column.C3, Row.R3),
            grid.getCell(Column.C4, Row.R2),
            grid.getCell(Column.C5, Row.R1)
        )
        val lineL6 = listOf(
            grid.getCell(Column.C1, Row.R6),
            grid.getCell(Column.C2, Row.R5),
            grid.getCell(Column.C3, Row.R4),
            grid.getCell(Column.C4, Row.R3),
            grid.getCell(Column.C5, Row.R2),
            grid.getCell(Column.C6, Row.R1)
        )
        val lineL6C2 = listOf(
            grid.getCell(Column.C2, Row.R6),
            grid.getCell(Column.C3, Row.R5),
            grid.getCell(Column.C4, Row.R4),
            grid.getCell(Column.C5, Row.R3),
            grid.getCell(Column.C6, Row.R2),
            grid.getCell(Column.C7, Row.R1)
        )
        return isIdenticalLine(lineL4) || hasFourConsecutive(lineL5) || hasFourConsecutive(lineL6) || hasFourConsecutive(lineL6C2)
    }

    private fun isIdenticalLine(line: List<String>): Boolean {
        val token = line.first()
        return token != Grid.EMPTY_CELL && line.all { it == token }
    }

    private fun hasFourConsecutive(line: List<String>): Boolean =
        (0..line.size - 4).any { start ->
            val token = line[start]
            token != Grid.EMPTY_CELL && (1..3).all { line[start + it] == token }
        }
}
