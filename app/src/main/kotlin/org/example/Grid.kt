package org.example

class Grid {
    private var token: Char? = null

    fun play(token: Char, column: Int) {
        this.token = token
    }

    fun text(): String {
        val top = (1..5).joinToString("\n") { ". . . . . . ." }
        val bottom = if (token != null) "$token . . . . . ." else ". . . . . . ."
        return "$top\n$bottom"
    }
}