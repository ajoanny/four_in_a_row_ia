package org.example

class Grid {
    private val column1 = mutableListOf<Char>()

    fun play(token: Char, column: Int) {
        column1.add(token)
    }

    fun text(): String {
        return (0..5).joinToString("\n") { row ->
            val tokenIndex = 5 - row
            val cell = if (tokenIndex < column1.size) column1[tokenIndex] else '.'
            "$cell . . . . . ."
        }
    }
}