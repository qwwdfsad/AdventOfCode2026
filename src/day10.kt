import kotlin.io.path.Path
import kotlin.io.path.readLines


fun main() {
    val lines = readInput("10").joinToString("\n").split("\n\n")

    var result = 1L
    for (lab in lines) {
        val lines = lab.split("\n").map { it.toCharArray() }

        val starts = ArrayList<Point>()
        val ends = ArrayList<Point>()
        lines.withIndex().forEach { (y, l) ->
            for ((x, v) in l.withIndex()) {
                if (v == '@') starts.add(Point(x, y))
                if (v == 'S') ends.add(Point(x, y))
            }
        }

        val visited = lines.map { BooleanArray(lines[0].size) { false } }
        val dirs = listOf(-1 to 0, 1 to 0, 0 to -1, 0 to 1)
        var labSum = 0L
        for (s in starts) {
            val queue = ArrayDeque<Pair<Point, Int>>()
            queue.add(s to 0)
            loop@ while (true) {
                val (p, d) = queue.removeFirst()
                for ((dx, dy) in dirs) {
                    val newCoord = Point(p.x + dx, p.y + dy)
                    if (visited[newCoord.y][newCoord.x]) continue
                    visited[newCoord.y][newCoord.x] = true
                    val v = lines[newCoord.y][newCoord.x]
                    if (v == '#') continue
                    if (v == 'S') {
                        labSum += d + 1
                        break@loop
                    }
                    queue.add(newCoord to (d + 1))
                }
            }
        }
        println(labSum)
        result *= labSum
    }
    println(result)
}
