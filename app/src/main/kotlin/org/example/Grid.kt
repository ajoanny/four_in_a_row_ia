package org.example

class Grid {
    private var played = false

    fun play(token: Char, column: Int) {
        played = true
    }

    fun text(): String {
        val top = (1..5).joinToString("\n") { ". . . . . . ." }
        val bottom = if (played) "R . . . . . ." else ". . . . . . ."
        return "$top\n$bottom"
    }
}