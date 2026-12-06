package com.pandarin

fun readInput(filePath: String) =
    object {}.javaClass.getResource(filePath)!!
        .readText()
        .split("\n")
        .filter { it.isNotBlank() }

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

fun <T> List<T>.permutationsWithRepetition(n: Int): Sequence<List<T>> = sequence {
    require(n >= 0) { "n must be non-negative" }
    if (n == 0) {
        yield(emptyList())
        return@sequence
    }

    for (item in this@permutationsWithRepetition) {
        for (perm in this@permutationsWithRepetition.permutationsWithRepetition(n - 1)) {
            yield(listOf(item) + perm)
        }
    }
}