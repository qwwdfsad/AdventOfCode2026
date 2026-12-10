import java.util.PriorityQueue

private val dirs = listOf(-1 to 0, 1 to 0, 0 to -1, 0 to 1)

fun main() {
    val lines = readInput("10").joinToString("\n").split("\n\n")
//    val lines = """
//#########################
//#@..#...#@....#.#@......#
//#.#.#.#.#.#####.#.#.#####
//#.#...#.#.#.....#.#.....#
//#.#######.#.###.#.#####.#
//#...#...#.#...#.#.#...#.#
//#.#.#.###.###.#.#.###.#.#
//#.#....S#.....#S#...#..S#
//#########################
//    """.trimIndent().split("\n\n")

    var result = 1L
    var firstTaskResult = 1L
    loop@ for (lab in lines) {
        val lines = lab.split("\n").map { it.toCharArray() }
        val starts = ArrayList<Point>()
        val goal = ArrayList<Point>()
        lines.withIndex().forEach { (y, l) ->
            for ((x, v) in l.withIndex()) {
                if (v == '@') starts.add(Point(x, y))
                if (v == 'S') goal.add(Point(x, y))
            }
        }

        val visited = HashMap<List<Point>, Int>()
        val individualDistances = goal.map { distances(it, lines) }
        firstTaskResult *= individualDistances.withIndex().map { (idx, d) -> d.getValue(starts[idx]) }.sum()
        val queue = PriorityQueue<List<Point>>(Comparator.comparing {
            visited.getValue(it) +
                    it.withIndex().map { (robotIdx, p) ->
                        individualDistances[robotIdx].getValue(p) }.max()
        })
        queue.add(starts)
        visited[starts] = 0
        while (queue.isNotEmpty()) {
            val vertex = queue.poll()
            val d = visited.getValue(vertex)
            if (vertex == goal) {
                result *= d
                println("Yay! $d")
                continue@loop
            }
            for ((dx, dy) in dirs) {
                val newOne = vertex.map { p ->
                    val ny = p.y + dy
                    val nx = p.x + dx
                    if (lines[ny][nx] == '#') p
                    else Point(nx, ny)
                }
                val prev = visited[newOne]
                if (newOne !in visited || (prev ?: Int.MAX_VALUE) > d + 1) {
                    if (prev != null) queue.remove(newOne)
                    visited[newOne] = d + 1
                    queue.add(newOne)
                }
            }
        }
    }
    println(firstTaskResult)
    println(result)
}

private fun distances(from: Point, graph: List<CharArray>): Map<Point, Int> {
    val answer = HashMap<Point, Int>()
    val queue = PriorityQueue<Point>(Comparator.comparing { answer.getValue(it) })
    answer[from] = 0
    queue.add(from)
    while (queue.isNotEmpty()) {
        val p = queue.poll()
        val d = answer.getValue(p)
        for ((dx, dy) in dirs) {
            val new = Point(p.x + dx, p.y + dy)
            if (new in answer || graph[p.y][p.x] == '#') continue
            answer[new] = d + 1
            queue.add(new)
        }
    }
    return answer
}
