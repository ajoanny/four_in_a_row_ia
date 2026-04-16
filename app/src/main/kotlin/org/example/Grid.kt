package org.example

class Grid {
    private val columns = mutableMapOf<Column, MutableList<Token>>()

    fun play(token: Token, column: Column) {
        columns.getOrPut(column) { mutableListOf() }.add(token)
    }

    fun text(): String {
        return (FIRST_ROW..LAST_ROW).joinToString(ROW_SEPARATOR) { row ->
            Column.entries.joinToString(CELL_SEPARATOR) { col ->
                val tokens = columns[col] ?: emptyList()
                val tokenIndex = LAST_ROW - row
                if (tokenIndex < tokens.size) tokens[tokenIndex].name else EMPTY_CELL
            }
        }
    }

    companion object {
        private const val FIRST_ROW = 0
        private const val LAST_ROW = 5
        private const val ROW_SEPARATOR = "\n"
        private const val CELL_SEPARATOR = " "
        private const val EMPTY_CELL = "."
    }
}