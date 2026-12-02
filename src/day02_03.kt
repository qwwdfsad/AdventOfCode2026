import kotlin.io.path.Path
import kotlin.io.path.readLines

fun main() {
    val program = readInput("02").single()
    val waypoints = "roygbv"
    var pos = 0
    var length = 0L
    val commandsLeft = program.groupingBy { it }.eachCount()
    for (i in 6 downTo 1) {
        val idx = i % 6
        val commands = commandsLeft[waypoints[idx]] ?: continue
        length += (if (idx == pos) 6 else (6 + idx - pos) % 6) + 6 * (commands - 1)
        pos = idx
    }
    println(length)
}
