package org.example.aoe2026

import kotlin.test.Test

fun main() {
//    0 3 6 9 12 15
//    1 3 6 10 15 21
//    10 13 16 21 30 45
    println("solve")
}

fun historyPrediction(history: String): Long {
    var prediction = 0L

    
    return prediction
}

fun solve(history: List<Long>): Long {
    val historyEvens = history.mapNotNull { if ((it.toInt() % 2) == 0) it else null }
    val historyOdds = history.mapNotNull { if ((it.toInt() % 2) == 0) null else it }
    val combined = historyEvens.mapIndexed { index, v -> v - historyOdds[index] }

    if (combined.last() == 0L) return 0L
    return solve(combined)
}