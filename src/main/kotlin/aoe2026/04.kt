package org.example.aoe2026

import kotlin.test.Test
import kotlin.test.assertEquals

class Solver04 {

    val wildCard = '?'
    val colors = charArrayOf('r', 'g', 'b', 'v', 'o', 'b', 'y')

    fun solve(input: String): Int {
        var sol = 0

        var windowSize = 1
        var match = false

        val barcode = input
        while (windowSize < barcode.length - 1 && !match) {
            val window = barcode.substring(0, windowSize)
            val subStringsWithWildCard = allSubstringsWildCard(window)
            var subStringWithWildCardMatch: String? = null

            for (i in windowSize until barcode.length step windowSize) {
                val toCompare = if (windowSize + i + 1 > barcode.length) {
                    barcode.substring(i)
                } else {
                    barcode.substring(i, windowSize + i)
                }
                if (subStringWithWildCardMatch == null) {
                    subStringWithWildCardMatch = subStringsWithWildCard.find {
                        equalWithWildCard(it, toCompare)
                    }
                    if (subStringWithWildCardMatch != null) continue else break
                }

                if (!equalWithWildCard(subStringWithWildCardMatch, toCompare)) {
                    windowSize++
                    match = false
                    break
                }
            }
            match = true
            sol = windowSize
        }

        return sol
    }

    fun allSubstringsWildCard(s: String): List<String> {
        var combinations = mutableListOf(s)
        s.forEachIndexed { index, ch ->
            if (ch == wildCard) {
                val newCombinations = mutableListOf<String>()
                combinations.forEach { c ->
                    colors.forEach {
                        val substring = c.replaceFirst(wildCard, it)
                        newCombinations.add(substring)
                    }
                }
                combinations = newCombinations.toMutableList()
            }
        }
        return combinations
    }

    fun equalWithWildCard(s1: String, s2: String): Boolean {
        s1.toCharArray().forEachIndexed { index, ch ->
            val s2Array = s2.toCharArray()
            if (index < s2Array.size && s2Array[index] != '?' && s2Array[index] != ch) {
                return false
            }
        }
        return true
    }
}

class Solver04Test {

    val s = Solver04()

    @Test
    fun samples() {
        val i1 = "rgbrgbrbgr"

        println(s.allSubstringsWildCard("ooo"))


        assertEquals(3, s.solve(i1))
    }

}