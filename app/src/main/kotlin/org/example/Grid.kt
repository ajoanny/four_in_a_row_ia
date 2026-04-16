package org.example

class Grid {
    private val column0 = mutableListOf<Char>()

    fun play(token: Char, column: Int) {
        column0.add(token)
    }

    fun text(): String {
        return (0..5).joinToString("\n") { row ->
            if (row >= 6 - column0.size) "${column0[5 - row]} . . . . . ." else ". . . . . . ."
        }
    }
}
