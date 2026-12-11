package org.example.aoe2026

import kotlin.test.Test
import kotlin.test.assertEquals

class Solver03 {

    fun solve(input: String) : Int {
        val matrix: Array<CharArray> = input
            .lines()
            .map { it.toCharArray() }
            .toTypedArray()

        val tree = '#'
        var sol = 0
        for (row in matrix.indices) {
            for (col in matrix[row].indices) {
                var colX = col + 1
                var rowX = row + 1
                while (colX <= matrix[col].size - 1 && rowX <= matrix.size - 1) {
                    if (matrix[row][col] == tree && matrix[row][colX] == tree
                        && matrix[rowX][col] == tree && matrix[rowX][colX] == tree) {
                        sol++
                    }
                    colX++
                    rowX++
                }

            }
        }
        return sol
    }

}

class Solver03Test {

    val solver = Solver03()

    @Test
    fun samples() {

        val s1 = requireNotNull(
            javaClass.getResource("/input03")
        ).readText().trim()


        assertEquals(0, solver.solve(s1))
    }
}