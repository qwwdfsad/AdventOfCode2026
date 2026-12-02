import kotlin.io.path.Path
import kotlin.io.path.readLines

fun main() {
    val program = readInput("02").single()
    val waypoints = "roygbv"

    var pos = 0
    var length = 0L
    val commandsLeft = program.groupingBy { it }.eachCount().toMutableMap()
    loop@ for (i in program.indices) {
        repeat(6) {
            val idx = (pos - it + 6) % 6
            val key = waypoints[idx]
            val left = commandsLeft[key] ?: 0
            if (left != 0) {
                commandsLeft[key] = left - 1
                length += if (idx > pos) idx - pos else 6 + idx - pos
                pos = idx
                continue@loop
            }
        }
    }
    println(length)
}
