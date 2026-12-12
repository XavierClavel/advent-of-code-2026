package com.xavierclavel.answers

import com.xavierclavel.answers.Day5_2.findReachableNumbers
import com.xavierclavel.answers.Day5_2.regexOperations
import com.xavierclavel.utils.getResourceAsText
import java.lang.Character.isDigit

object Day5_2 {
    const val regexOperations = """\[([^\]\[]+)\]"""

    fun Int.applyOperation(input: String): Int {
        val result = when {
            input.all { isDigit(it) } -> this.toString().plus(input).toInt()
            input.startsWith("*") -> this * input.drop(1).toInt()
            input.startsWith("/") -> this / input.drop(1).toInt()
            input.contains("->") -> {
                val replaceOperation = input.split("->")
                this.toString().replace(replaceOperation[0], replaceOperation[1]).toInt()
            }

            input == "oct" -> this.toString(8).toInt()
            input == "bksp" -> this.toString().dropLast(1).ifEmpty { "0" }.toInt()
            else -> this
        }
        return if (result <= 9999) result else this
    }

    fun Int.findReachableNumbers(operations: List<String>): Set<Int> =
        operations.map { this.applyOperation(it) }.toSet()


}

fun main() {
    val rawData = getResourceAsText("/day5_input.csv")!!.trim()
    val operations = Regex(regexOperations).findAll(rawData).map { it.groupValues[1] }.toList()

    val reachedNumbers = mutableSetOf(0)
    val numbersToProcess = mutableListOf(0)
    while (numbersToProcess.isNotEmpty()) {
        val target = numbersToProcess[0]
        numbersToProcess.removeAt(0)
        val reachedNumbersFromTarget = target.findReachableNumbers(operations)
        val newlyReachedNumbers = reachedNumbersFromTarget.filter { it !in reachedNumbers }
        reachedNumbers.addAll(newlyReachedNumbers)
        numbersToProcess.addAll(newlyReachedNumbers)
    }
    val result = reachedNumbers.sum()
    println(operations)
    println(result)
}

