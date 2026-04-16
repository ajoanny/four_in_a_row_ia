package org.example

class Grid {
    private var playedToken: Char? = null
    private var count = 0

    fun play(token: Char, column: Int) {
        playedToken = token
        count++
    }

    fun text(): String {
        return (0..5).joinToString("\n") { row ->
            if (row >= 6 - count) "$playedToken . . . . . ." else ". . . . . . ."
        }
    }
}
