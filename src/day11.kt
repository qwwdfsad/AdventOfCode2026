import kotlin.io.path.Path
import kotlin.io.path.readLines


fun main() {
    val lines = readInput("11").map { it.removePrefix("acc = ") }
    var acc = 2026L

    for (line in lines) {
        val split = line.split(" ")
        if (split.size > 3) {
            val ok = if (split[5] == ">") {
                acc > split[6].toLong()
            } else {
                acc < split[6].toLong()
            }
            if (!ok) continue
        }
        if (split[1] == "+") {
            acc += split[2].toLong()
        } else {
            acc = split[0].toLong() - acc
        }
    }
    println(acc)
}
