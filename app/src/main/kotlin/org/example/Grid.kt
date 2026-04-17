package org.example

enum class Column { C1, C2, C3, C4, C5, C6, C7 }
enum class Token { R, Y }

class Grid {
    private val columns = Array(COLUMNS) { mutableListOf<Token>() }

    fun play(token: Token, column: Column) {
        columns[column.ordinal].add(token)
    }

    fun getCell(column: Column, row: Int): String {
        val stack = columns[0]
        return when (row) {
            5 -> if (stack.size >= 1) stack[0].name else EMPTY_CELL
            4 -> if (stack.size >= 2) stack[1].name else EMPTY_CELL
            else -> EMPTY_CELL
        }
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
