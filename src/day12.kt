import java.util.PriorityQueue

// left, right, top, bottom
private val dirs = listOf(0 to -1, 0 to 1, -1 to 0, 1 to 0)

// dir x dir -> steps
private typealias Dists = Array<LongArray>
private val INF = Long.MAX_VALUE / 2

private data class Door(val y: Int, val x: Int, val side: Int)

private typealias P = Pair<Int, Int>

fun main() {
    val expansions = 8
    val rooms = readInput("12").joinToString("\n").trim().split("\n\n\n").associate { room ->
        val (name, recursive, mundane) = room.split("\n\n")
        name.substringAfter('"').first() to (recursive.split("\n") to mundane.split("\n"))
    }

    fun bfs(lab: List<String>): Dists {
        val starts = ArrayList<P>()
        val lastY = lab.size - 1
        val lastX = lab[0].length - 1
        val top = 0 to lab[0].indexOfFirst { it == '.' } // indexOfSingle
        val bottom = lastY to lab.last().indexOfFirst { it == '.' }
        val left = lab.indices.indexOfFirst { lab[it][0] == '.' } to 0
        val right = lab.indices.indexOfFirst { lab[it][lastX] == '.' } to lastX
        starts.addAll(listOf(left, right, top, bottom))
        return Array(4) {
            val visited = HashSet<P>()
            val queue = ArrayDeque<Pair<P, Int>>()
            val distances = HashMap<P, Int>()
            queue.add(starts[it] to 0)
            while (queue.isNotEmpty()) {
                val (p, d) = queue.removeFirst()
                if (!visited.add(p)) continue
                distances[p] = d
                for ((dy, dx) in dirs) {
                    val newP = (p.first + dy to p.second + dx)
                    if (lab.getOrNull(newP.first)?.getOrNull(newP.second) != '.') continue
                    queue.addLast( newP to (d + 1))
                }
            }
            LongArray(4) {
                distances[starts[it]]?.toLong() ?: INF
            }
        }
    }


    val schematics = rooms.mapValues { it.value.first }
    // Expanded room -> Dists
    var dists = rooms.mapValues {
        bfs(it.value.second)
    }

    repeat(expansions + 1) {
        dists = expand(schematics, dists)
    }
    println(dists.getValue('T')[0][1])
}

private data class Node(val p: P, val side: Int)

fun expand(rooms: Map<Char, List<String>>, dists: Map<Char, Dists>): Map<Char, Dists> {
    fun distances(from: Node, lab: List<String>): LongArray {
        val distances = HashMap<Node, Long>()
        val queue = PriorityQueue<Pair<Node, Long>>(Comparator.comparing { it.second })
        queue.add(from to 0)
        val answer = LongArray(4) { INF}
        while (queue.isNotEmpty()) {
            val (node, dist) = queue.poll()
            val p = node.p
            val side = node.side
            if (node in distances) continue
            distances[node] = dist

            val roomDists = dists.getValue(lab[p.first][p.second])[side]
            for ((exit, dp) in dirs.withIndex()) {
                val (dy, dx) = dp
                val nextP = p.first + dy to p.second + dx
                if (lab.getOrNull(nextP.first)?.getOrNull(nextP.second) == null) {
                    answer[exit] = minOf(answer[exit], dist + roomDists[exit])
                    continue
                }
                if (roomDists[exit] == INF) continue
                queue.add(Node(nextP, exit xor 1) to dist + roomDists[exit] + 1)
            }
        }
        return answer
    }

    return dists.mapValues { (room, _) ->
        // listOf(0 to -1, 0 to 1, -1 to 0, 1 to 0)
        // left, right, upper, lower
        val lab = rooms.getValue(room)
        val my = (lab.size - 1) / 2
        val mx = (lab[0].length - 1) / 2
        Array<LongArray>(4) {
            val p = when (it) {
                0 -> my to 0
                1 -> my to lab[0].length - 1
                2 -> 0 to mx
                3 -> lab.size - 1 to mx
                else -> error("")
            }
            distances(Node(p, it), lab)
        }
    }
}
