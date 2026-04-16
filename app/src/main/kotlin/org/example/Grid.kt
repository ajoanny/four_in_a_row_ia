package org.example

class Grid {
    private val columns = Array(7) { mutableListOf<Char>() }

    fun play(token: Char, column: Int) {
        columns[column].add(token)
    }

    fun text(): String {
        return (0..5).joinToString("\n") { row ->
            (0..6).joinToString(" ") { col ->
                val stack = columns[col]
                if (row >= 6 - stack.size) "${stack[5 - row]}" else "."
            }
        }
    }
}
