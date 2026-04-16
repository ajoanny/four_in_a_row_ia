package org.example

class Grid {
    private val column1 = mutableListOf<Char>()
    private val column2 = mutableListOf<Char>()

    fun play(token: Char, column: Int) {
        if (column == 1) column1.add(token)
        else column2.add(token)
    }

    fun text(): String {
        return (0..5).joinToString("\n") { row ->
            val tokenIndex = 5 - row
            val c1 = if (tokenIndex < column1.size) column1[tokenIndex].toString() else "."
            val c2 = if (tokenIndex < column2.size) column2[tokenIndex].toString() else "."
            "$c1 $c2 . . . . ."
        }
    }
}