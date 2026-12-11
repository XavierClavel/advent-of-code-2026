package com.xavierclavel.answers

import com.xavierclavel.utils.getResourceAsText
import java.lang.Character.isDigit

object Day5_1 {

    fun Int.applyOperation(input: String): Int =
        when {
            input.all { isDigit(it)} -> this + input.toInt()
            input.startsWith("*") -> this * input.drop(1).toInt()
            input.startsWith("/") -> this / input.drop(1).toInt()
            input.contains("->") -> {
                val replaceOperation = input.split("->")
                this.toString().replace(replaceOperation[0], replaceOperation[1]).toInt()
            }
            input == "oct" -> this.toString(8).toInt()
            input == "bksp" -> this.toString().dropLast(1).toInt()
            else -> this
        }
}

// \[([^\]\[]+)\]
fun main() {
    val codes = getResourceAsText("/day5_input.csv")!!.trim().split(Regex("\\[([^\\]\\[]+)\\]"))
    println(codes)
    val result = codes.sumOf { Day4_1.findSmallestPatternSize(it) }
    println(result)
}

