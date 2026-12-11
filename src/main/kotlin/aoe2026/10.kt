package org.example.aoe2026

import java.util.Stack
import kotlin.test.Test

sealed interface CheckerResult {
    data object CheckSuccess : CheckerResult
    data object CheckIncomplete : CheckerResult
    data class CheckError(val score: Long) : CheckerResult
}

val scores = mapOf(')' to 3L, ']' to 57L, '}' to 1197L, '>' to 25137L)
val chunkPair = mapOf(')' to '(', ']' to '[', '}' to '{', '>' to '<')

fun scoreChecker(input: String): Long =
    input.split("\n").fold(0L) { acc, chunk ->
        when (val result = chunksChecker(chunk)) {
            is CheckerResult.CheckError -> acc + result.score
            else -> acc
        }
    }

fun chunksChecker(chunks: String): CheckerResult {
    val stack = Stack<Char>()
    chunks.toCharArray().forEach {
        if (it == '(' || it == '[' || it == '{' || it == '<') {
            stack.add(it)
        } else {
            if (stack.isEmpty()) return CheckerResult.CheckIncomplete
            val c = stack.pop()
            if (chunkPair[it] != c) return CheckerResult.CheckError(scores[it] ?: 0)
        }
    }
    return CheckerResult.CheckSuccess
}

class Solve10Test {

    @Test
    fun solver10() {
        val sample = "[({(<(())[]>[[{[]{<()<>>\n" +
                "[(()[<>])]({[<{<<[]>>(\n" +
                "{([(<{}[<>[]}>{[]{[(<()>\n" +
                "(((({<>}<{<{<>}{[]{[]{}\n" +
                "[[<[([]))<([[{}[[()]]]\n" +
                "[{[{({}]{}}([{[{{{}}([]\n" +
                "{<[[]]>}<{[{[{[]{()[[[]\n" +
                "[<(<(<(<{}))><([]([]()\n" +
                "<{([([[(<>()){}]>(<<{{\n" +
                "<{([{{}}[<[[[<>{}]]]>[]]"

        val input = requireNotNull(
            javaClass.getResource("/input10.txt")
        ).readText().trim()

        println(scoreChecker(input))
    }

}
