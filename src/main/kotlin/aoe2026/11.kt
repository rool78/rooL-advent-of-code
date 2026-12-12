package org.example.aoe2026

import kotlin.test.Test

fun historyPrediction(history: String): Long {
    return history.split("\n").fold(0L) { acc, v ->
        val l = v.split(" ").map { it.toLong() }
        acc + solve(l, l.last())
    }
}

fun solve(history: List<Long>, prediction: Long): Long {
    if (history.all { it == 0L }) return prediction
    println("history! $history")
    val combined = mutableListOf<Long>()
    for (i in 0..<history.size-1) {
        combined.add((history[i+1] - history[i]))
    }
    return solve(combined, prediction + combined.last())
}

class Solve11Test {

    @Test
    fun solve() {
//        0 3 6 9 12 15
//        1 3 6 10 15 21
//        10 13 16 21 30 45

        val i = "0 3 6 9 12 15\n" +
                "1 3 6 10 15 21\n" +
                "10 13 16 21 30 45"

        val input = requireNotNull(
            javaClass.getResource("/input11.txt")
        ).readText().trim()

        println(historyPrediction(input))
    }
}
