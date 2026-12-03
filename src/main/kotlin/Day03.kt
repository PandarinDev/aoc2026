package com.pandarin

import kotlin.collections.forEach

private const val TREE = '#'

private typealias Square = Set<Coordinate>

private data class Coordinate(val x: Int, val y: Int) {
    operator fun minus(other: Coordinate) = Coordinate(x - other.x, y - other.y)
    operator fun plus(other: Coordinate) = Coordinate(x + other.x, y + other.y)
}

private fun solveForCombinations(trees: Set<Coordinate>, combinations: List<Pair<Coordinate, Coordinate>>): Int {
    val countedSquares = mutableSetOf<Square>()
    var result = 0
    combinations.forEach { (first, second) ->
        val diff = second - first
        val bottomLeft = Coordinate(first.x - diff.y, first.y + diff.x)
        val bottomRight = bottomLeft + diff
        if (trees.contains(bottomLeft) && trees.contains(bottomRight)) {
            val square = setOf(first, second, bottomLeft, bottomRight)
            if (!countedSquares.contains(square)) {
                countedSquares.add(square)
                result += 1
            }
        }
    }
    return result
}

fun main() {
    val input = readInput("/day03.txt")
    val trees = input.withIndex().flatMap { (y, line) ->
        line.withIndex()
            .filter { it.value == TREE }
            .map { (x, _) -> Coordinate(x, y) }
    }.toSet()

    val totalCombinations = combinations(trees)
    val sameLineCombinations = totalCombinations.filter { (first, second) -> first.y == second.y }
    println("Day03#Part 1: ${solveForCombinations(trees, sameLineCombinations)}")
    println("Day03#Part 2: ${solveForCombinations(trees, totalCombinations)}")
}