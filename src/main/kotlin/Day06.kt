package com.pandarin

private data class Node(
    val value: Int,
    val connections: Set<Int>
)

// Bidirectional edge, overrides equals and hashCode so only stored once in sets for both directions
private data class Edge(
    val first: Int,
    val second: Int
) {

    override fun equals(other: Any?): Boolean {
        if (other === this) return true
        if (other !is Edge) return false
        return (first == other.first && second == other.second) || (first == other.second && second == other.first)
    }

    override fun hashCode(): Int {
        return (first + second) * 31 + (first * second)
    }

}

private data class Graph(
    val values: Set<Int>,
    val edges: Set<Edge>
) {

    private val edgeCache = mutableMapOf<Int, List<Edge>>()

    fun cornerNodes(): List<Int> = values.filter { numEdges(it) == 2 }

    fun edgesFrom(n: Int): List<Edge> {
        return edgeCache.computeIfAbsent(n) { edges.filter { it.first == n || it.second == n } }
    }

    fun numEdges(n: Int) = edgesFrom(n).size

}

private fun parseNode(entry: String): Node {
    val separator = entry.indexOf('-')
    val value = entry.substring(0, separator).toInt()
    val connections = entry.substring(separator + 1).split(',').map { it.toInt() }.toSet()
    return Node(value, connections)
}

private fun parseGraph(nodes: List<Node>): Graph {
    val edges = nodes.flatMap { node -> node.connections
        .map { connection -> node.value to connection }
        .map { Edge(it.first, it.second) }
    }.toSet()
    val values = edges.flatMap { listOf(it.first, it.second) }.toSet()
    return Graph(values, edges)
}

private fun shortestPath(start: Int, destination: Int, graph: Graph): Int {
    if (start == destination) return 0

    val observedEdges = mutableSetOf<Edge>()
    val queue = ArrayDeque<List<Int>>()
    queue.add(listOf(start))
    while (queue.isNotEmpty()) {
        val prefix = queue.removeFirst()
        val lastValue = prefix.last()
        val newEdges = graph
            .edgesFrom(lastValue)
            .filter { !observedEdges.contains(it) }
        for (edge in newEdges) {
            if (edge.first == destination || edge.second == destination) {
                return prefix.size
            }
            observedEdges.add(edge)
            val newValue = if (edge.first == lastValue) edge.second else edge.first
            queue.add(prefix + newValue)
        }
    }
    throw IllegalStateException("No path between nodes '$start' and '$destination'")
}

fun main() {
    val graph = parseGraph(readInput("/day06.txt").map { parseNode(it.trimEnd()) })

    // The center node is equally far away from each corner
    val cornerNodes = graph.cornerNodes()
    val centerNode = graph.values.first { value ->
        val distances = cornerNodes.map { corner -> shortestPath(value, corner, graph) }
        distances.withIndex().drop(1).all { (i, value) -> value == distances[i - 1] }
    }
    println("Day06#Part1: $centerNode")
}