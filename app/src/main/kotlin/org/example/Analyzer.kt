package org.example

class Analyzer(private val grid: Grid) {

    fun hasWinner(): Boolean = lines().any { hasFourConsecutive(it) }

    fun isDraw(): Boolean =
        !hasWinner() && Column.entries.all { grid.getCell(it, Row.R1) != Grid.EMPTY_CELL }

    private fun lines(): List<List<String>> = rows() + columns() + descendingDiagonals() + ascendingDiagonals()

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

    private fun ascendingDiagonals(): List<List<String>> {
        val seeds = listOf(Pair(0, 3), Pair(0, 4), Pair(0, 5), Pair(1, 5), Pair(2, 5), Pair(3, 5))
        return seeds.map { (startCol, startRow) ->
            val length = minOf(startRow + 1, Column.entries.size - startCol)
            (0 until length).map { offset ->
                grid.getCell(Column.entries[startCol + offset], Row.entries[startRow - offset])
            }
        }
    }

    private fun hasFourConsecutive(line: List<String>): Boolean =
        (0..line.size - 4).any { start ->
            val token = line[start]
            token != Grid.EMPTY_CELL && (1..3).all { line[start + it] == token }
        }
}
