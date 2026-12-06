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

fun <T> choose(container: Iterable<T>, n: Int): List<List<T>> {
    // TODO: implement
    return emptyList()
}