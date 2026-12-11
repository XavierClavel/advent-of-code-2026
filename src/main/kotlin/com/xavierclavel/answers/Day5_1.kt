package com.xavierclavel.answers

import com.xavierclavel.answers.Day5_1.applyOperation
import com.xavierclavel.answers.Day5_1.getAllPermutationsOfSize
import com.xavierclavel.answers.Day5_1.getAllPermutationsOfSizeAtMost
import com.xavierclavel.answers.Day5_1.regexOperations
import com.xavierclavel.utils.getResourceAsText
import java.lang.Character.isDigit

object Day5_1 {
    const val regexOperations = """\[([^\]\[]+)\]"""

    fun Int.applyOperation(input: String): Int =
        when {
            input.all { isDigit(it)} -> this.toString().plus(input).toInt()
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

    fun <T> List<T>.getAllPermutationsOfSize(n: Int): Set<List<T>> =
        when {
            n < 1 -> throw Exception("Invalid input, must be > 0")
            n == 1 -> this.map { listOf(it) }.toSet()
            else -> this.indices
                .flatMap { loopIndex ->
                    this
                        //get all n-1 permutations of items
                        //.filterIndexed { index, _ -> index != loopIndex } //uncomment for no reuse of used item in permutation
                        .getAllPermutationsOfSize(n-1)
                        .map { permutations -> listOf(this[loopIndex]) + permutations }
                }
                .toSet()
        }

    fun <T> List<T>.getAllPermutationsOfSizeAtMost(n: Int): Set<List<T>> =
        (1 until n+1).flatMap { this.getAllPermutationsOfSize(it) }.toSet()

}

fun main() {
    val rawData = getResourceAsText("/day5_input.csv")!!.trim()
    val operations = Regex(regexOperations).findAll(rawData).map { it.groupValues[1] }.toList()
    val permutations = operations.getAllPermutationsOfSizeAtMost(3)
    val result = permutations.map {
        it.fold(0) { acc, op ->
            acc.applyOperation(op)
        }
    }.distinct().sum()
    println(operations)
    println(result)
}

