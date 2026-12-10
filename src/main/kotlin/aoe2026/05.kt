package org.example.aoe2026

import kotlin.test.Test
import kotlin.test.assertEquals

class Solve05 {

    fun solve(input: String): Long {
        //[bksp] [0->3] [*6] [7] [oct] [*8] [1] [1->9] [/2]
        val options = arrayOf(
            "[bksp]", "[0->3]", "[*6]",
            "[7]", "[oct]", "[*8]",
            "[1]", "[1->9]", "[/2]"
        )

        //[9] [*9] [/2] [1->9] [oct] [bksp]
//        val firstSlotOptions = arrayOf("[9]")
//        val nextSlotOptions = arrayOf("[9]", "[*9]", "[/2]", "[1->9]", "[oct]", "[bksp]")

        val allOptions = mutableListOf<String>()
        options.forEach { first ->
            allOptions.add(first)
            options.forEach { second ->
                allOptions.add(first + second)
                options.forEach { third ->
                    allOptions.add(first + second + third)
                }
            }
        }
        val results = mutableSetOf<Long>()
        allOptions.forEach {
            results.add(calculate(it))
        }

        return results.fold(0L) { acc, v ->
            acc + v
        }
    }

    fun calculate(operation: String): Long {
        val elements = Regex("""\[([^]]+)]""")
            .findAll(operation)
            .map { it.groupValues[1] }
            .toList()

        var result = 0L
        elements.forEach {
            if (it.length == 1) result = (result.toString() + it).toLong()
            if (it.startsWith("*")) result = (result * it.substring(1).toLong())
            if (it.startsWith("/")) result = (result / it.substring(1).toLong())
            if (it == "bksp") result =
                (result.toString().substring(0, result.toString().length - 1)).toLongOrNull() ?: 0
            if (it.contains("->")) {
                result = (result.toString()
                    .replace(
                        it.first(),
                        it.last()
                    )).toLong()
            }
            if (it.contains("oct")) {
                result = result.toString(8).toLong()
            }
        }
        return result
    }

}

class Solve05Test {

    val s = Solve05()

    @Test
    fun sample() {

        assertEquals(0, s.solve(""))
    }
}