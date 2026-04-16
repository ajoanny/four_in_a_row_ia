package org.example

class Grid {
    private var token: Char? = null
    private var secondToken: Char? = null

    fun play(token: Char, column: Int) {
        if (this.token == null) this.token = token
        else this.secondToken = token
    }

    fun text(): String {
        val row4 = if (secondToken != null) "$secondToken . . . . . ." else ". . . . . . ."
        val row5 = if (token != null) "$token . . . . . ." else ". . . . . . ."
        return ". . . . . . .\n. . . . . . .\n. . . . . . .\n. . . . . . .\n$row4\n$row5"
    }
}