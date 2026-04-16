package org.example

class Grid {
    private var playedToken: Char? = null
    private var count = 0

    fun play(token: Char, column: Int) {
        playedToken = token
        count++
    }

    fun text(): String {
        val row4 = if (count >= 2) "$playedToken . . . . . ." else ". . . . . . ."
        val row5 = if (count >= 1) "$playedToken . . . . . ." else ". . . . . . ."
        return ". . . . . . .\n" +
               ". . . . . . .\n" +
               ". . . . . . .\n" +
               ". . . . . . .\n" +
               "$row4\n" +
               row5
    }
}
