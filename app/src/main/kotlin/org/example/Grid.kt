package org.example

class Grid {
    private val column0 = mutableListOf<Char>()
    private val column1 = mutableListOf<Char>()

    fun play(token: Char, column: Int) {
        if (column == 0) column0.add(token) else column1.add(token)
    }

    fun text(): String {
        return (0..5).joinToString("\n") { row ->
            val c0 = if (row >= 6 - column0.size) "${column0[5 - row]}" else "."
            val c1 = if (row >= 6 - column1.size) "${column1[5 - row]}" else "."
            "$c0 $c1 . . . . ."
        }
    }
}
