package com.pandarin

private sealed class Operation {

    data class Append(val value: Int) : Operation()
    data class Multiply(val value: Int) : Operation()
    data class Divide(val value: Int) : Operation()
    data class Replace(val first: Int, val second: Int) : Operation()
    class Octal : Operation()
    class Backspace : Operation()

}

private fun parseOperation(operation: String): Operation {
    if (operation.length <= 2) {
        throw IllegalArgumentException("Invalid operation '$operation'")
    }
    val unwrapped = operation.substring(1, operation.length - 1)
    if (unwrapped == "oct") {
        return Operation.Octal()
    }
    if (unwrapped == "bksp") {
        return Operation.Backspace()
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

private fun execute(operations: List<Operation>): Int {
    // TODO: Implement
    return 0
}

fun main() {
    val operations = readInput("/day05.txt")[0].split(' ').map { parseOperation(it) }
    val choices = choose(operations, 3)
    val result = choices.sumOf { execute(it) }
    println("Day05#Part1: $result")
}