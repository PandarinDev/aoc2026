package com.pandarin

import kotlin.collections.sortedByDescending
import kotlin.collections.take

private typealias ListSort<T> = List<T>.() -> List<T>

fun main() {
    val input = readInput("/day01.txt")
        .map { it.toInt() }
        .groupBy { it }
        .map { it.key to it.value.size }
    val solve = { sortingFunction: ListSort<Pair<Int, Int>> ->
        sortingFunction(input).take(3).map { it.first }.reduce { acc, i -> acc * i }
    }
    println("Day1#Part1: ${solve { sortedByDescending { it.second } }}")
    println("Day1#Part2: ${solve { sortedBy { it.second } }}")
}