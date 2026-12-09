package com.xavierclavel.answers

import com.xavierclavel.answers.Day2_2.getDistance
import com.xavierclavel.utils.getResourceAsText

object Day2_2 {
    const val PATTERN = "roygbvroygbv"

    fun getDistance(from: Char, to: Char): Int {
        val indexFrom = Day2_1.PATTERN.indexOf(from)
        val indexTo = Day2_1.PATTERN.mapIndexed { index, c -> c to index }
            .filter { it.first == to && it.second > indexFrom }
            .minBy { it.second }
            .second
        return indexTo - indexFrom
    }
}

fun main() {
    val data = getResourceAsText("/day2_input.txt")!!
        .trim()
        .toList()
        .groupBy { it }
        .toList()
        .sortedBy { "rvbgyo".indexOf(it.first) }
        .flatMap { it.second }

    val result = data
        .foldIndexed(0) { index, acc, value ->
            val from = data.elementAtOrElse(index - 1) {'r'}
            val distance = getDistance(from,value)
            acc.plus(distance)
        }

    println(result)
}

