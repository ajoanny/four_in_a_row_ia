package org.example

class Grid {
    private val columns = Array(7) { mutableListOf<Char>() }

    fun play(token: Char, column: Int) {
        columns[column].add(token)
    }

    fun text(): String {
        return (0..5).joinToString(ROW_SEPARATOR) { row ->
            (0..6).joinToString(CELL_SEPARATOR) { col ->
                val stack = columns[col]
                if (row >= 6 - stack.size) "${stack[5 - row]}" else EMPTY_CELL
            }
        }
    }

    companion object {
        const val EMPTY_CELL = "."
        const val CELL_SEPARATOR = " "
        const val ROW_SEPARATOR = "\n"
    }
}
