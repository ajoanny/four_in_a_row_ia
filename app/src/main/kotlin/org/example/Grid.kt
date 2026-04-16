package org.example

enum class Column { C1, C2, C3, C4, C5, C6, C7 }

class Grid {
    private val columns = Array(COLUMNS) { mutableListOf<Char>() }

    fun play(token: Char, column: Column) {
        columns[column.ordinal].add(token)
    }

    fun text(): String {
        return (0 until ROWS).joinToString(ROW_SEPARATOR) { row ->
            (0 until COLUMNS).joinToString(CELL_SEPARATOR) { col ->
                val stack = columns[col]
                if (row >= ROWS - stack.size) "${stack[ROWS - 1 - row]}" else EMPTY_CELL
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
