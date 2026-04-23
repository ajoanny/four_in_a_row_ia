package org.example

import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import io.mockk.verifySequence
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class FourInARowTest {

    @Test
    fun `when status returns ONGOING then Y it plays each turn with column from input`() {
        val game = mockk<Game>(relaxed = true)
        every { game.status() } returnsMany listOf(Status.ONGOING, Status.ONGOING, Status.Y)
        every { game.player() } returns Token.Y
        val grid = mockk<Grid>(relaxed = true)
        val input = mockk<Input>()
        every { input.get() } returnsMany listOf(Column.C1, Column.C2)
        val output = mockk<Output>(relaxed = true)
        val fourInARow = FourInARow(game, grid, input, output)

        fourInARow.play()

        verifySequence {
            game.play(Column.C1)
            game.play(Column.C2)
        }
    }

    @Test
    fun `output print is called with grid text when play is called`() {
        val game = mockk<Game>(relaxed = true)
        every { game.status() } returnsMany listOf(Status.ONGOING, Status.Y)
        every { game.player() } returns Token.Y
        val grid = mockk<Grid>(relaxed = true)
        every { grid.text() } returns "GRID"
        val input = mockk<Input>()
        every { input.get() } returns Column.C1
        val output = mockk<Output>(relaxed = true)
        val fourInARow = FourInARow(game, grid, input, output)

        fourInARow.play()

        verify { output.print("GRID") }
    }

    @Test
    fun `the column given by input is played on game when play is called`() {
        val game = mockk<Game>(relaxed = true)
        every { game.status() } returnsMany listOf(Status.ONGOING, Status.Y)
        every { game.player() } returns Token.Y
        val grid = mockk<Grid>(relaxed = true)
        val input = mockk<Input>()
        every { input.get() } returns Column.C1
        val output = mockk<Output>(relaxed = true)
        val fourInARow = FourInARow(game, grid, input, output)

        fourInARow.play()

        verify { game.play(Column.C1) }
    }

    @Test
    fun `output print is called with Player Y when play is called`() {
        val game = mockk<Game>(relaxed = true)
        every { game.status() } returnsMany listOf(Status.ONGOING, Status.Y)
        every { game.player() } returns Token.Y
        val grid = mockk<Grid>(relaxed = true)
        val input = mockk<Input>()
        every { input.get() } returns Column.C1
        val output = mockk<Output>(relaxed = true)
        val fourInARow = FourInARow(game, grid, input, output)

        fourInARow.play()

        verify { output.print("Player: Y") }
    }
}
