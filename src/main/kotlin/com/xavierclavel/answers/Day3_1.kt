package com.xavierclavel.answers

import com.xavierclavel.utils.getResourceAsText

object Day3_1 {
    data class Tree(
        val x: Int,
        val y: Int,
    )

    data class Rectangle(
        val upLeft: Tree,
        val upRight: Tree,
        val downLeft: Tree,
        val downRight: Tree
    ) {
        fun isSquare(): Boolean = upRight.x - upLeft.x == downLeft.y - upLeft.y

        override fun toString(): String {
            return "$upLeft $upRight $downLeft $downRight"
        }
    }
}

fun main() {
    val treesCoordinates = getResourceAsText("/day3_input.txt")!!.trim().split("\n")
        .map { it.trim().toList().mapIndexedNotNull { x, string -> x.takeIf { string == '#' } } }
        .flatMapIndexed { y, xCoordinates -> xCoordinates.map { Day3_1.Tree(it, y) }}

    println(treesCoordinates.count())

    val squareCoordinates = treesCoordinates.flatMap { leftUpTree ->
        val rightCandidates = treesCoordinates.filter { it.x > leftUpTree.x && it.y == leftUpTree.y }.ifEmpty { return@flatMap listOf() }
        val downCandidates = treesCoordinates.filter { it.y > leftUpTree.y && it.x == leftUpTree.x  }.ifEmpty { return@flatMap listOf() }

        val rectangles = rightCandidates.flatMap {  rightUpCandidate ->
            downCandidates.mapNotNull { downLeftCandidate ->
                treesCoordinates.find { it.x == rightUpCandidate.x && it.y == downLeftCandidate.y }?.let { Day3_1.Rectangle(leftUpTree, rightUpCandidate, downLeftCandidate, it) }
            }
        }

        return@flatMap rectangles.filter { it.isSquare() }
    }


    println(squareCoordinates.count())
}

