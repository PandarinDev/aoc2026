package com.pandarin

import kotlin.math.min

private const val WILDCARD = '?'
private val COLORS = listOf('r', 'o', 'y', 'g', 'b', 'v')

private fun spanSequence(sequence: String): List<String> {
    // If there is no wildcard simply return the sequence
    val wildcardIndex = sequence.indexOf(WILDCARD)
    if (wildcardIndex == -1) {
        return listOf(sequence)
    }

    // Otherwise substitute the first wildcard and recurse
    return COLORS.flatMap {
        spanSequence(sequence.replaceRange(wildcardIndex..wildcardIndex, it.toString()))
    }
}

private fun sequenceGenerator(entry: String) = iterator {
    var startIdx = 0
    var length = 1
    while (startIdx < entry.length) {
        while (startIdx + length < entry.length) {
            val rawSequence = entry.substring(startIdx, startIdx + length)
            val spannedSequence = spanSequence(rawSequence)
            spannedSequence.forEach { yield(it) }
            length += 1
        }
        startIdx += 1
        length = 1
    }
    yield(entry)
}

private fun matches(entry: String, sequence: String): Boolean {
    if (entry == sequence) {
        return true
    }
    if (sequence.length > entry.length) {
        return false
    }
    var windowStart = 0
    val equalsSequence = { window: String ->
        window.withIndex().all {
            it.value == '?' || it.value == sequence[it.index]
        }
    }
    while (windowStart <= entry.length) {
        val window = entry.substring(windowStart, min(windowStart + sequence.length, entry.length))
        if (!equalsSequence(window)) {
            return false
        }
        windowStart += sequence.length
    }
    return true
}

private fun findShortestSequence(entry: String): Int {
    val generator = sequenceGenerator(entry)
    var shortestSequence: String? = null
    while (generator.hasNext()) {
        val sequence = generator.next()
        if (matches(entry, sequence) && (shortestSequence == null || sequence.length < shortestSequence.length)) {
            shortestSequence = sequence
        }
    }
    // Fall back to entry length as entry always matches itself
    return shortestSequence?.length ?: entry.length
}

fun main() {
    val entries = readInput("/day04.txt")
    val part1Result = entries.sumOf { findShortestSequence(it) }
    println("Day04#Part1: $part1Result")
    // TODO: Part2 currently runs out of memory - spanning needs to be replaced with something more clever
    val part2Result = findShortestSequence(entries.joinToString(""))
    println("Day04#Part2: $part2Result")
}