package com.pandarin

import kotlin.collections.sortedByDescending
import kotlin.collections.take

private typealias ListSort<T> = List<T>.() -> List<T>

fun readInput() =
    object {}.javaClass.getResource("/input.txt")!!
        .readText()
        .split("\n")
        .filter { it.isNotBlank() }

fun main() {
    val input = readInput().map { it.toInt() }.groupBy { it }.map { it.key to it.value.size }
    val solve = { sortingFunction: ListSort<Pair<Int, Int>> ->
        sortingFunction(input).take(3).map { it.first }.reduce { acc, i -> acc * i }
    }
    println("Day1#Part1: ${solve { sortedByDescending { it.second } }}")
    println("Day1#Part2: ${solve { sortedBy { it.second } }}")
}