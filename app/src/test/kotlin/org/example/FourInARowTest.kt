package org.example

import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import io.mockk.verifyOrder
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

        verifyOrder {
            game.play(Column.C1)
            game.play(Column.C2)
        }
    }

    @Test
    fun `when the party is over it prints the status`() {
        val game = mockk<Game>(relaxed = true)
        every { game.status() } returnsMany listOf(Status.ONGOING, Status.Y)
        every { game.player() } returns Token.Y
        val grid = mockk<Grid>(relaxed = true)
        val input = mockk<Input>()
        every { input.get() } returns Column.C1
        val output = mockk<Output>(relaxed = true)
        val fourInARow = FourInARow(game, grid, input, output)

        fourInARow.play()

        verify { output.print("Y") }
    }

    @Test
    fun `for each turn it displays the current player`() {
        val game = mockk<Game>(relaxed = true)
        every { game.status() } returnsMany listOf(Status.ONGOING, Status.ONGOING, Status.Y)
        every { game.player() } returnsMany listOf(Token.Y, Token.R)
        val grid = mockk<Grid>(relaxed = true)
        val input = mockk<Input>()
        every { input.get() } returns Column.C1
        val output = mockk<Output>(relaxed = true)
        val fourInARow = FourInARow(game, grid, input, output)

        fourInARow.play()

        verifyOrder {
            output.print("Player: Y")
            output.print("Player: R")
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
