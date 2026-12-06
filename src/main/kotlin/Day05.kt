package com.pandarin

private sealed class Operation {

    data class Append(val value: Int) : Operation() {
        override fun execute(current: Int): Int = (current.toString() + value.toString()).toInt()
    }

    data class Multiply(val value: Int) : Operation() {
        override fun execute(current: Int): Int = current * value
    }

    data class Divide(val value: Int) : Operation() {
        override fun execute(current: Int): Int = current / value
    }

    data class Replace(val first: Int, val second: Int) : Operation() {
        override fun execute(current: Int): Int =
            current.toString().replace(first.toString()[0], second.toString()[0]).toInt()
    }

    data object Octal : Operation() {
        override fun execute(current: Int): Int = current.toString(8).toInt()
    }

    data object Backspace : Operation() {
        override fun execute(current: Int): Int {
            val currentStr = current.toString()
            val result = currentStr.substring(0, currentStr.length - 1)
            return if (result.isNotEmpty()) result.toInt() else 0
        }
    }

    abstract fun execute(current: Int): Int

}

private fun parseOperation(operation: String): Operation {
    if (operation.length <= 2) {
        throw IllegalArgumentException("Invalid operation '$operation'")
    }
    val unwrapped = operation.substring(1, operation.length - 1)
    if (unwrapped == "oct") {
        return Operation.Octal
    }
    if (unwrapped == "bksp") {
        return Operation.Backspace
    }
    if (unwrapped.startsWith('*')) {
        return Operation.Multiply(unwrapped.substring(1).toInt())
    }
    if (unwrapped.startsWith('/')) {
        return Operation.Divide(unwrapped.substring(1).toInt())
    }
    val replaceIndex = unwrapped.indexOf("->")
    if (replaceIndex != -1) {
        val first = unwrapped.substring(0, replaceIndex).toInt()
        val second = unwrapped.substring(replaceIndex + 2).toInt()
        return Operation.Replace(first, second)
    }
    return Operation.Append(unwrapped.toInt())
}

fun main() {
    val operations = readInput("/day05.txt")[0].split(' ').map { parseOperation(it) }
    val permutations = operations.permutationsWithRepetition(3)
    val result = permutations
        .map { it.fold(0) { acc, curr -> curr.execute(acc) } }
        .distinct()
        .sum()
    println("Day05#Part1: $result")
}