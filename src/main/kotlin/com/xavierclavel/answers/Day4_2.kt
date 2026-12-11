package com.xavierclavel.answers

import com.xavierclavel.utils.getResourceAsText

object Day4_2 {

    fun findSmallestPatternSize(input: String): Int {
        val minPatternSize = input.filter { it != '?' }.toList().distinct().size
        if (minPatternSize == 0) return 1
        val maxPatternSize = input.length
        if (minPatternSize == maxPatternSize) return minPatternSize
        patternSize@ for (patternSize in minPatternSize..< maxPatternSize) {
            val words = input.chunked(patternSize) { it.padEnd(patternSize, '?') }
            wordsCheck@ for (i in 0..<patternSize) {
                if (words.map { it[i] }.distinct().count { it != '?' } > 1) continue@patternSize
            }
            return patternSize
        }
        return maxPatternSize
    }
}

fun main() {
    val code = getResourceAsText("/day4_input.csv")!!.trim().split("\n").joinToString("")
    val result = Day4_2.findSmallestPatternSize(code)
    println(result)
}

