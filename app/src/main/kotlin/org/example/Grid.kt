package org.example

class Grid {
    private val columns = mutableMapOf<Column, MutableList<Token>>()

    fun play(token: Token, column: Column) {
        columns.getOrPut(column) { mutableListOf() }.add(token)
    }

    fun text(): String {
        return (0..5).joinToString(ROW_SEPARATOR) { row ->
            Column.entries.joinToString(CELL_SEPARATOR) { col ->
                val tokens = columns[col] ?: emptyList()
                val tokenIndex = 5 - row
                if (tokenIndex < tokens.size) tokens[tokenIndex].name else EMPTY_CELL
            }
        }
    }

    companion object {
        private const val ROW_SEPARATOR = "\n"
        private const val CELL_SEPARATOR = " "
        private const val EMPTY_CELL = "."
    }
}