package com.pandarin

import kotlin.math.min

private const val WILDCARD = '?'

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

private fun resolveWildcards(entry: String, sequence: String): String {
    val wildcardIndices = sequence.withIndex().filter { it.value == WILDCARD }.map { it.index }
    val substitutions = mutableMapOf<Int, Char>()
    for (wildcardIndex in wildcardIndices) {
        var startIndex = sequence.length
        while (startIndex <= entry.length) {
            val window = entry.substring(startIndex, min(startIndex + sequence.length, entry.length))
            if (wildcardIndex < window.length && window[wildcardIndex] != WILDCARD) {
                substitutions[wildcardIndex] = window[wildcardIndex]
                break
            }
            startIndex += sequence.length
        }
    }
    return substitutions
        .map { it.key to it.value }
        .fold(sequence) { acc, subst -> acc.replaceRange(subst.first..subst.first, subst.second.toString()) }
}

private fun findShortestSequence(entry: String): Int {
    if (entry.isEmpty()) throw IllegalArgumentException("Entry must not be empty")
    var length = 1
    while (length <= entry.length) {
        val sequence = entry.substring(0, length)
        val resolved = resolveWildcards(entry, sequence)
        if (matches(entry, resolved)) {
            return length
        }
        length += 1
    }
    return entry.length
}

fun main() {
    val entries = readInput("/day04.txt")
    val part1Result = entries.sumOf { findShortestSequence(it) }
    println("Day04#Part1: $part1Result")
    val part2Result = findShortestSequence(entries.joinToString(""))
    println("Day04#Part2: $part2Result")
}