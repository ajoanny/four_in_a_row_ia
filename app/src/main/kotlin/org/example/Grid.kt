package org.example

class Grid {
    private val columns = mutableMapOf<Int, MutableList<Char>>()

    fun play(token: Char, column: Int) {
        columns.getOrPut(column) { mutableListOf() }.add(token)
    }

    fun text(): String {
        return (0..5).joinToString("\n") { row ->
            (1..7).joinToString(" ") { col ->
                val tokens = columns[col] ?: emptyList()
                val tokenIndex = 5 - row
                if (tokenIndex < tokens.size) tokens[tokenIndex].toString() else "."
            }
        }
    }
}