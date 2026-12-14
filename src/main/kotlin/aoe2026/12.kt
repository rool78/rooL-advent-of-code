package org.example.aoe2026

import kotlin.test.Test

fun solve(races: Map<Long, Long>): Long =
    races.toList().fold(1L) { acc, race ->
        acc * breakRecordPossibilities(race.first, race.second)
    }

fun breakRecordPossibilities(time: Long, distance: Long): Long {
    var possibilities = 0L
    for (i in 1..<time) {
        if ((time - i) * i > distance) possibilities++
    }
    return possibilities
}


class Solve12Test {

    @Test
    fun solve() {
//        val input = "Time:      7  15   30\n" +
//                    "Distance:  9  40  200"

//        val puzzleInput = "Time:        50     74     86     85\n" +
//                          "Distance:   242   1017   1691   1252"
        val raceData = mapOf(50748685L to 242101716911252L)

        println(solve(raceData))
    }
}
