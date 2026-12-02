import kotlin.io.path.Path
import kotlin.io.path.readLines

fun main() {
    val program = readInput("02").single().toCharArray()
    val waypoints = "roygbv"
    var pos = 0
    var length = 0
    for (command in program) {
        val idx = waypoints.indexOf(command)
        length += if (idx > pos) idx - pos else 6 + idx - pos
        pos = idx
    }
    println(length)
}
