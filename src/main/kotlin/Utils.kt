package com.pandarin

fun readInput(filePath: String) =
    object {}.javaClass.getResource(filePath)!!
        .readText()
        .split("\n")
        .filter { it.isNotBlank() }