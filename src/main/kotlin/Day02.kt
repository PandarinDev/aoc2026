package com.pandarin

private enum class Color(val value: Char) {
    RED('r'), ORANGE('o'), YELLOW('y'), GREEN('g'), BLUE('b'), VIOLET('v');

    fun distance(other: Color) = if (this == other) {
        Color.entries.size
    }
    else {
        (Color.entries.size + other.ordinal - this.ordinal) % Color.entries.size
    }
}

private fun toColor(c: Char) = Color.entries.first { it.value == c }

private fun chooseBestColor(input: String, current: Color, chosenIndices: MutableSet<Int>, accumulator: Int): Int {
    val maxDistance = input.withIndex()
        .filterNot { chosenIndices.contains(it.index) }
        .map { it.index to toColor(it.value).distance(current) }
        .maxByOrNull { it.second } ?: return accumulator
    chosenIndices.add(maxDistance.first)
    return chooseBestColor(
        input = input,
        current = toColor(input[maxDistance.first]),
        chosenIndices = chosenIndices,
        accumulator = accumulator + maxDistance.second
    )
}

fun main() {
    val input = readInput("/day02.txt")[0]
    // Prepend 'r' to the input as a starting point
    val part1Result = ('r' + input).zipWithNext().sumOf { (a, b) -> toColor(a).distance(toColor(b)) }
    println("Day02#Part1: $part1Result")

    val part2Result = chooseBestColor(input, Color.RED, mutableSetOf(), 0)
    println("Day02#Part2: $part2Result")
}