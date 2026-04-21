package org.example

enum class Column { C1, C2, C3, C4, C5, C6, C7 }
enum class Row { R1, R2, R3, R4, R5, R6 }
enum class Token { R, Y }

class ColumnFilledException(column: Column) : Exception("Column $column is already full")

class Grid {
    private val columns = Array(COLUMNS) { mutableListOf<Token>() }

    fun play(token: Token, column: Column) {
        val stack = columns[column.ordinal]
        if (stack.size >= ROWS) throw ColumnFilledException(column)
        stack.add(token)
    }

    fun getCell(column: Column, row: Row): String {
        val stack = columns[column.ordinal]
        val index = ROWS - 1 - row.ordinal
        return stack.getOrNull(index)?.name ?: EMPTY_CELL
    }

    fun text(): String {
        return (0 until ROWS).joinToString(ROW_SEPARATOR) { row ->
            (0 until COLUMNS).joinToString(CELL_SEPARATOR) { col ->
                val stack = columns[col]
                if (row >= ROWS - stack.size) stack[ROWS - 1 - row].name else EMPTY_CELL
            }
        }
    }

    companion object {
        const val ROWS = 6
        const val COLUMNS = 7
        const val EMPTY_CELL = "."
        const val CELL_SEPARATOR = " "
        const val ROW_SEPARATOR = "\n"
    }
}
