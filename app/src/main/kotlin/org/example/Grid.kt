package org.example

class Grid {
    fun play(token: Char, column: Int) {}

    fun text(): String {
        return """
            . . . . . . .
            . . . . . . .
            . . . . . . .
            . . . . . . .
            . . . . . . .
            . . . . . . .
        """.trimIndent()
    }
}
