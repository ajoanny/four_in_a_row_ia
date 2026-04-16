package org.example

class Grid {
    fun play(token: Char, column: Int) {}

    fun text(): String {
        val row = ". . . . . . ."
        return (1..6).joinToString("\n") { row }
    }
}
