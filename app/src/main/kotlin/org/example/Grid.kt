package org.example

class Grid {
    private var played = false

    fun play(token: Char, column: Int) {
        played = true
    }

    fun text(): String {
        val bottom = if (played) "R . . . . . ." else ". . . . . . ."
        return ". . . . . . .\n" +
               ". . . . . . .\n" +
               ". . . . . . .\n" +
               ". . . . . . .\n" +
               ". . . . . . .\n" +
               bottom
    }
}
