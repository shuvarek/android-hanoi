// SPDX-License-Identifier: MIT
package com.shuvarek.hanoi.game

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class HanoiStateTest {

    @Test
    fun `initial state has all disks on first peg`() {
        val state = HanoiState.initial(4)
        assertEquals(listOf(4, 3, 2, 1), state.pegs[0])
        assertTrue(state.pegs[1].isEmpty())
        assertTrue(state.pegs[2].isEmpty())
        assertEquals(0, state.moves)
        assertFalse(state.isWon)
        assertEquals(15, state.minMoves)
    }

    @Test
    fun `legal move transfers top disk`() {
        val state = HanoiState.initial(3).move(0, 2)
        assertEquals(listOf(3, 2), state.pegs[0])
        assertEquals(listOf(1), state.pegs[2])
        assertEquals(1, state.moves)
    }

    @Test
    fun `cannot move from empty peg`() {
        val state = HanoiState.initial(3)
        assertFalse(state.canMove(1, 0))
        assertFalse(state.canMove(2, 0))
    }

    @Test
    fun `cannot place bigger disk on smaller`() {
        val state = HanoiState.initial(3).move(0, 2)
        assertFalse(state.canMove(0, 2))
        assertTrue(state.canMove(2, 0))
        assertTrue(state.canMove(2, 1))
    }

    @Test(expected = IllegalArgumentException::class)
    fun `move throws on illegal move`() {
        HanoiState.initial(3).move(1, 2)
    }

    @Test
    fun `optimal solution for three disks takes seven moves`() {
        var state = HanoiState.initial(3)
        val solution = listOf(
            0 to 2,
            0 to 1,
            2 to 1,
            0 to 2,
            1 to 0,
            1 to 2,
            0 to 2,
        )
        for ((from, to) in solution) {
            assertTrue("Move $from -> $to should be legal", state.canMove(from, to))
            state = state.move(from, to)
        }
        assertEquals(7, state.moves)
        assertEquals(state.minMoves, state.moves)
        assertTrue(state.isWon)
        assertEquals(listOf(3, 2, 1), state.pegs[2])
    }

    @Test
    fun `move clears selection`() {
        val state = HanoiState.initial(3).withSelection(0).move(0, 1)
        assertEquals(null, state.selectedPeg)
    }
}
