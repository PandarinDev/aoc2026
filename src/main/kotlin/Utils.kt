package com.pandarin

fun readInput(filePath: String) =
    object {}.javaClass.getResource(filePath)!!
        .readText()
        .split("\n")
        .filter { it.isNotBlank() }

data class Coordinate(val x: Int, val y: Int) {
    operator fun minus(other: Coordinate) = Coordinate(x - other.x, y - other.y)
    operator fun plus(other: Coordinate) = Coordinate(x + other.x, y + other.y)
}

fun <T> combinations(container: Iterable<T>): List<Pair<T, T>> {
    val result = mutableListOf<Pair<T, T>>()
    container.withIndex().forEach { first ->
        container.withIndex().forEach { second ->
            if (first.index != second.index) {
                result.add(first.value to second.value)
            }
        }
    }
    return result
}

fun <T> conditionalPermutationsWithRepetition(container: List<T>, condition: (List<T>) -> Boolean) = sequence {
    val prefixes = ArrayDeque<List<T>>()
    prefixes.add(emptyList())
    while (prefixes.isNotEmpty()) {
        val prefix = prefixes.removeFirst()
        for (item in container) {
            val branch = prefix + item
            if (condition(branch)) {
                yield(branch)
                prefixes.addLast(branch)
            }
        }
    }
}

fun <T> permutationsWithRepetition(container: List<T>, n: Int) = conditionalPermutationsWithRepetition(container) {
    it.size <= n
}
