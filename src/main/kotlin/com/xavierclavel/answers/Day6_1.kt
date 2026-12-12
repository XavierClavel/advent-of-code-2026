package com.xavierclavel.answers

import com.xavierclavel.answers.Day6_1.findNodesAtDistance
import com.xavierclavel.answers.Day6_1.intersect
import com.xavierclavel.answers.Day6_1.parseLine
import com.xavierclavel.utils.getResourceAsText
import kotlin.math.pow

object Day6_1 {

    class Node(
        val id: Int,
        val neighbors: MutableSet<Node> = mutableSetOf(),
    ) {
        override fun toString(): String {
            return "$id -> ${neighbors.joinToString("-") { it.id.toString() }}"
        }

        override fun equals(other: Any?): Boolean {
            return if (other is Node) {
                id == other.id
            } else super.equals(other)
        }
    }

    fun parseLine(input: String): Pair<Int, Set<Int>> {
        val nodes = input.split('-')
        return nodes[0].toInt() to nodes[1].split(",").map { it.toInt() }.toSet()
    }

    fun findShortestDistance(nodeA: Node, nodeB: Node): Int {
        var currentDistance = 0
        val traveledNodes = mutableSetOf<Node>()
        var newNodes = listOf<Node>(nodeA)
        if (nodeA == nodeB) {
            return 0
        }
        while(newNodes.isNotEmpty()){
            currentDistance++
            val reachableNodes = newNodes.flatMap { it.neighbors }.filter { it !in traveledNodes }
            if (nodeB in reachableNodes) {
                return currentDistance
            }
            traveledNodes.addAll(newNodes)
            newNodes = reachableNodes

        }
        return -1
    }

    fun findNodesAtDistance(nodeA: Node, distance: Int): List<Node> {
        var currentDistance = 0
        val traveledNodes = mutableSetOf<Node>()
        var newNodes = listOf<Node>(nodeA)
        while(currentDistance < distance){
            currentDistance++
            val reachableNodes = newNodes.flatMap { it.neighbors }.filter { it !in traveledNodes }.distinct()
            traveledNodes.addAll(newNodes)
            newNodes = reachableNodes
        }
        return newNodes
    }

    fun <T> List<List<T>>.intersect(): List<T> =
        this.fold(this[0]) {acc, list -> acc.intersect(list.toSet()).toList()}


}

fun main() {
    val nodesById = mutableMapOf<Int, Day6_1.Node>()
    val rawData = getResourceAsText("/day6_input.txt")!!.trim().split("\n")
    rawData.forEach { line ->
        val result = parseLine(line)
        val baseNode = nodesById.getOrPut(result.first) { Day6_1.Node(result.first) }
        val childNodes = result.second.map { id ->
            nodesById
                .getOrPut(id) { Day6_1.Node(id) }
                .apply { neighbors.add(baseNode) }
        }
        baseNode.neighbors.addAll(childNodes)
    }
    val corners = nodesById.values.filter { it.neighbors.size == 2 }
    val gridSize = nodesById.size.toFloat().pow(0.5f).toInt()
    val maxDistanceToReachAnyNode = 2 * gridSize - 2
    val centerNode = corners.take(3).map { findNodesAtDistance(it,maxDistanceToReachAnyNode/2) }.intersect()
    println(centerNode[0].id)
}

