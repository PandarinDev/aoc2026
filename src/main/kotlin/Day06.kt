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

    fun edgesFrom(n: Int) = edges.filter { it.first == n || it.second == n }
    fun numEdges(n: Int) = edges.count { it.first == n || it.second == n }

}

private fun parseNode(entry: String): Node {
    val separator = entry.indexOf('-')
    val value = entry.substring(0, separator).toInt()
    val connections = entry.substring(separator + 1).split(',').map { it.toInt() }.toSet()
    return Node(value, connections)
}

private fun parseGraph(nodes: List<Node>): Graph {
    val values = nodes.map { it.value }.toSet()
    val edges = nodes.flatMap { node -> node.connections
        .map { connection -> node.value to connection }
        .map { Edge(it.first, it.second) }
    }.toSet()
    return Graph(values, edges)
}

private fun numStepsBetween(start: Int, destination: Int, graph: Graph): Int {
    if (start == destination) return 0

    val observedEdges = mutableSetOf<Edge>()
    val queue = ArrayDeque<List<Int>>()
    queue.add(listOf(start))
    while (queue.isNotEmpty()) {
        val prefix = queue.removeFirst()
        val lastValue = prefix.last()
        val lastValueEdges = graph.numEdges(lastValue)
        val newEdges = graph
            .edgesFrom(lastValue)
            .filter {
                val newValue = if (it.first == lastValue) it.second else it.first
                val requiredEdges = when (lastValueEdges) {
                    2 -> 3
                    else -> 4
                }
                graph.numEdges(newValue) == requiredEdges
            }
            .filter { !observedEdges.contains(it) }
        for (edge in newEdges) {
            if (edge.first == destination || edge.second == destination) {
                return prefix.size + 1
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
    // Any corner node should do as distance from corners should be equal in a grid
    val cornerNode = graph.values.firstOrNull { graph.numEdges(it) == 2 } ?:
        throw IllegalStateException("No corner node")
    // Find the node with 4 edges that we can traverse to in the most amount of steps
    val centerNode = graph.values.asSequence()
        .filter { graph.numEdges(it) == 4 }
        .maxBy { numStepsBetween(cornerNode, it, graph) }
    println(centerNode)
}