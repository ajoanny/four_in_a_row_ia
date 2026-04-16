package org.example

class Grid {
    private var playedToken: Char? = null

    fun play(token: Char, column: Int) {
        playedToken = token
    }

    fun text(): String {
        val bottom = if (playedToken != null) "$playedToken . . . . . ." else ". . . . . . ."
        return ". . . . . . .\n" +
               ". . . . . . .\n" +
               ". . . . . . .\n" +
               ". . . . . . .\n" +
               ". . . . . . .\n" +
               bottom
    }
}
