package org.example

class Grid {
    private val columns = mutableMapOf<Column, MutableList<Char>>()

    fun play(token: Char, column: Column) {
        columns.getOrPut(column) { mutableListOf() }.add(token)
    }

    fun text(): String {
        return (0..5).joinToString("\n") { row ->
            Column.entries.joinToString(" ") { col ->
                val tokens = columns[col] ?: emptyList()
                val tokenIndex = 5 - row
                if (tokenIndex < tokens.size) tokens[tokenIndex].toString() else "."
            }
        }
    }
}