package org.example.aoe2026

import kotlin.math.pow
import kotlin.test.Test

fun solve09(input: String): Int {
    return input.split("\n").fold(0, { acc, v ->
        acc + calculateCardPoints(v)
    })
}

private fun calculateCardPoints(card: String): Int {
    val numbers = card.split("|")[0].substringAfter(":").trim().split(" ").mapNotNull {
        if (it == "") null else it.trim().toInt()
    }
    println(numbers)

    val winningNumbers = card.split("|")[1].trim().split(" ").mapNotNull {
        if (it == "") null else it.trim().toInt()
    }.toSet()
    println(winningNumbers)

    var matches = 0
    numbers.forEach {
        if (winningNumbers.contains(it)) matches++
    }
    if (matches == 0) return 0
    return 2.0.pow(matches-1).toInt()
}


class Solve09Test {

    @Test
    fun solveTest() {
        val input = requireNotNull(
            javaClass.getResource("/input09.txt")
        ).readText().trim()

        val i = "Card 1: 41 48 83 86 17 | 83 86  6 31 17  9 48 53\n" +
                "Card 2: 13 32 20 16 61 | 61 30 68 82 17 32 24 19\n" +
                "Card 3:  1 21 53 59 44 | 69 82 63 72 16 21 14  1\n" +
                "Card 4: 41 92 73 84 69 | 59 84 76 51 58  5 54 83\n" +
                "Card 5: 87 83 26 28 32 | 88 30 70 12 93 22 82 36\n" +
                "Card 6: 31 18 13 56 72 | 74 77 10 23 35 67 36 11"

        println(solve09(input))




    }

}