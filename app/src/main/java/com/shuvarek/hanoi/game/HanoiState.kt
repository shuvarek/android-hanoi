// SPDX-License-Identifier: MIT
package com.shuvarek.hanoi.game

data class HanoiState(
    val diskCount: Int,
    val pegs: List<List<Int>>,
    val moves: Int = 0,
    val selectedPeg: Int? = null,
) {
    val minMoves: Int get() = (1 shl diskCount) - 1

    val isWon: Boolean get() = pegs[2].size == diskCount

    fun canMove(from: Int, to: Int): Boolean {
        if (from !in pegs.indices || to !in pegs.indices || from == to) return false
        val fromPeg = pegs[from]
        if (fromPeg.isEmpty()) return false
        val disk = fromPeg.last()
        val toPeg = pegs[to]
        return toPeg.isEmpty() || toPeg.last() > disk
    }

    fun move(from: Int, to: Int): HanoiState {
        require(canMove(from, to)) { "Illegal move from peg $from to peg $to" }
        val movingDisk = pegs[from].last()
        val newPegs = pegs.mapIndexed { index, peg ->
            when (index) {
                from -> peg.dropLast(1)
                to -> peg + movingDisk
                else -> peg
            }
        }
        return copy(pegs = newPegs, moves = moves + 1, selectedPeg = null)
    }

    fun withSelection(peg: Int?): HanoiState = copy(selectedPeg = peg)

    companion object {
        fun initial(diskCount: Int): HanoiState = HanoiState(
            diskCount = diskCount,
            pegs = listOf((diskCount downTo 1).toList(), emptyList(), emptyList()),
        )
    }
}
