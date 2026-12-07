package org.example.aoe2026

import kotlin.test.Test
import kotlin.test.assertEquals

class Solver07 {

    fun solve(input: String): Int =
        input.split("\n").fold(0, { acc, range ->
            if (overlaps(range)) {
                acc + 1
            } else{
                acc
            }
        })


    fun overlaps(input: String): Boolean {
        val ranges = input.split(',')
        val r1a = ranges[0].substringBefore('-')
        val r1b = ranges[0].substringAfter('-')
        val r2a = ranges[1].substringBefore('-')
        val r2b = ranges[1].substringAfter('-')
        return (r1a.toInt() <= r2a.toInt() && r1b.toInt() >= r2b.toInt()
                || r2a.toInt() <= r1a.toInt() && r2b.toInt() >= r1b.toInt())

    }

    fun solve2(input: String): Int =
        input.split("\n").fold(0, { acc, range ->
            if (partialOverlap(range)) {
                acc + 1
            } else{
                acc
            }
        })


    fun partialOverlap(input: String): Boolean {
        val ranges = input.split(',')
        val r1a = ranges[0].substringBefore('-')
        val r1b = ranges[0].substringAfter('-')
        val r2a = ranges[1].substringBefore('-')
        val r2b = ranges[1].substringAfter('-')
        return (r1a.toInt() <= r2a.toInt() && r1b.toInt() >= r2a.toInt()
                || r2a.toInt() <= r1a.toInt() && r2b.toInt() >= r1a.toInt())

    }

}

class Solver07Test {



    @Test
    fun sample() {

        val input = requireNotNull(
            javaClass.getResource("/input07.txt")
        ).readText().trim()


        assertEquals(2, Solver07().solve2(input))
    }


}