package com.xavierclavel.answers

import com.xavierclavel.answers.Day3_2.distance
import com.xavierclavel.utils.getResourceAsText
import kotlin.math.abs

object Day3_2 {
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
        fun isSquare(): Boolean = listOf(distance(upLeft, upRight), distance(upRight,downRight), distance(downRight,downLeft)).all { it == distance(downLeft, upLeft) }
                && distance(upLeft, downRight) == distance(upRight, downLeft)


        fun hasTree(tree: Tree): Boolean = upLeft == tree || upRight == tree || downLeft == tree || downRight == tree

        override fun equals(other: Any?): Boolean {
            if (other !is Rectangle) return super.equals(other)
            val rectangle = other as Rectangle
            return rectangle.hasTree(upLeft) && rectangle.hasTree(upRight) && rectangle.hasTree(downLeft) && rectangle.hasTree(downRight)
        }

        override fun toString(): String {
            return "$upLeft $upRight $downLeft $downRight"
        }
    }

    fun distance(tree1: Tree, tree2: Tree) = abs(tree2.x - tree1.x) + abs(tree2.y - tree1.y)

}

//Treat every rotation as clockwise
fun main() {
    val treesCoordinates = getResourceAsText("/day3_input.txt")!!.trim().split("\n")
        .map { it.trim().toList().mapIndexedNotNull { x, string -> x.takeIf { string == '#' } } }
        .flatMapIndexed { y, xCoordinates -> xCoordinates.map { Day3_2.Tree(it, y) }}

    val total = treesCoordinates.count()

    val squareCoordinates = treesCoordinates.flatMapIndexed { index, upLeftTree ->
        println("$index/$total")

        val upRightCandidates = treesCoordinates.filter { it.x > upLeftTree.x && it.y >= upLeftTree.y}.ifEmpty { return@flatMapIndexed listOf() }
        val downLeftCandidates = treesCoordinates.filter { it.y > upLeftTree.y }.ifEmpty { return@flatMapIndexed listOf() }

        upRightCandidates.flatMap { upRightCandidate ->
            downLeftCandidates.flatMap{ downLeftCandidate ->
                if (downLeftCandidate == upRightCandidate) return@flatMap listOf()

                val baseline = distance(upRightCandidate, upLeftTree)
                if (distance(downLeftCandidate, upLeftTree) != baseline) return@flatMap listOf()
                return@flatMap treesCoordinates.filter { it.x > downLeftCandidate.x && it.y > upRightCandidate.y}
                    .filter { it != upLeftTree }
                    .filter {it.x >= upRightCandidate.x || it.y >= downLeftCandidate.y}
                    .map { Day3_2.Rectangle(upLeftTree, upRightCandidate, downLeftCandidate, it) }
                    .filter { it.isSquare() }
            }
        }

    }
    println(squareCoordinates.count())


}

