package com.xavierclavel.answers

import com.xavierclavel.utils.getResourceAsText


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
        .sortedByDescending { it.second }
        .take(3)
        .map { it.first }
        .fold(1, Int::times)


    println(result)
}