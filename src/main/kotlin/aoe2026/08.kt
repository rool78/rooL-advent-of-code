package org.example.aoe2026

import kotlin.jvm.javaClass
import kotlin.math.absoluteValue
import kotlin.test.Test

const val LEVEL_MIN_DIFF = 1
const val LEVEL_MAX_DIFF = 3

fun solve08(input: String): Int =
    input.split("\n").count { isSafeReport(it) }

private fun isSafeReport(report: String, isLastAttempt: Boolean = false): Boolean {
    val reportLevels = report.split(" ").map { it.toInt() }
    if (reportLevels[0] == reportLevels[1]) return false
    val isIncrease = reportLevels[0] < reportLevels[1]

    for (i in 1..<reportLevels.size) {
        val isErrorReport = when {
            reportLevels[i - 1] == reportLevels[i] -> true
            isIncrease && reportLevels[i - 1] > reportLevels[i] -> true
            !isIncrease && reportLevels[i - 1] < reportLevels[i] -> true
            (reportLevels[i - 1] - reportLevels[i]).absoluteValue !in LEVEL_MIN_DIFF..LEVEL_MAX_DIFF -> true
            else -> false
        }
        if (isErrorReport) {
            if (!isLastAttempt) {
                val reportAttempt1 = reportLevels.mapIndexedNotNull { index, e ->
                    if (index == i -1) null else e
                }.fold("") { acc, i ->
                    "$acc $i"
                }.trim()

                val reportAttempt2 = reportLevels.mapIndexedNotNull { index, e ->
                    if (index == i) null else e
                }.fold("") { acc, i ->
                    "$acc $i"
                }.trim()
                return isSafeReport(reportAttempt1, true) ||
                        isSafeReport(reportAttempt2, true)
            } else {
                return false
            }
        }
    }
    return true
}

class Solver08Test {

    @Test
    fun solve() {
        val input = requireNotNull(
            javaClass.getResource("/input08.txt")
        ).readText().trim()

//        val i = "1 3 2 4 5"
        val i = "8 6 4 7 1"

//        println(i.removeRange(0, 1))

        println(solve08(input))
    }

}
