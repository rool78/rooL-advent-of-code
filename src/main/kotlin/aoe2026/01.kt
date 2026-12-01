package org.example.aoe2026

import kotlin.test.Test
import kotlin.test.assertEquals

class Solver01 {

    operator fun invoke(input: String): Long {
        val list = input.split("\n")

        val c = list.groupingBy { it }.eachCount()

        return c.toList().sortedByDescending { it.second }.take(3).fold(1, { v, acc ->
            v * acc.first.toInt()
        })
    }


}

class Solver012 {

    operator fun invoke(input: String): Long {
        val list = input.split("\n")

        val c = list.groupingBy { it }.eachCount()

        return c.toList().sortedBy { it.second }.take(3).fold(1, { v, acc ->
            v * acc.first.toInt()
        })
    }


}


class Solver01Test {

    private val solver = Solver012()

    @Test
    fun sampleCase() {
        val input = "57\n" +
                "57\n" +
                "55\n" +
                "57\n" +
                "76\n" +
                "78\n" +
                "57\n" +
                "45\n" +
                "43\n" +
                "78\n" +
                "43\n" +
                "76\n" +
                "43\n" +
                "78\n" +
                "57\n" +
                "45\n" +
                "57\n" +
                "76\n" +
                "43\n" +
                "43\n" +
                "76"

        val result = solver(input)
        assertEquals(186276, result)
    }

    @Test
    fun solveInput() {
        val input = requireNotNull(
            javaClass.getResource("/input01.txt")
        ).readText().trim()

        val result = solver(input)
        assertEquals(186276, result)
    }
}

