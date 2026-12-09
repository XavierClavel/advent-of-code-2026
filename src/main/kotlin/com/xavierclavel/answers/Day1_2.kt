package com.xavierclavel.answers

import com.xavierclavel.utils.getResourceAsText

object Day1_2 {
    const val START_INDEX = 50
    const val DIAL_SIZE = 100

    fun toDelta(s: String): Int {
        if (s.length < 2) {
            throw Exception("Invalid input: '$s'")
        }
        val operation = s[0]
        val amount = s.substring(1).toInt()

        return when (operation) {
            'R' -> amount
            'L' -> -amount
            else -> throw Exception("Invalid operation: '${s[0]}'")
        }
    }

}



fun main() {
    val data = getResourceAsText("/day1_input.csv")!!
    val result = data
        .split("\n")
        .map { it.trim() }
        .filter { it.isNotEmpty() }
        .map { it.toInt() }
        .groupBy { it }
        .mapValues { it.value.size }
        .toList()
        .sortedBy { it.second }
        .take(3)
        .map { it.first }
        .fold(1, Int::times)


    println(result)
}