package com.xavierclavel.answers

import com.xavierclavel.utils.getResourceAsText

object Day4_1 {

    fun findSmallestPatternSize(input: String): Int {
        val minPatternSize = input.filter { it != '?' }.toList().distinct().size
        if (minPatternSize == 0) return 1
        val maxPatternSize = input.length
        if (minPatternSize == maxPatternSize) return minPatternSize
        for (patternSize in minPatternSize..< maxPatternSize) {
            val words = input.chunked(patternSize)
            for (i in 0..minPatternSize) {}
        }
        return maxPatternSize
    }
}

fun main() {
    val codes = getResourceAsText("/day4_input.csv")!!.trim().split("\n")
    val result = codes.sumOf { Day4_1.findSmallestPatternSize(it) }
    println(result)
}

