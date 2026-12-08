import kotlin.io.path.Path
import kotlin.io.path.readLines


fun main() {
    val start = 11
    val length = 3

    var current = "_12345"
    var iter = 0
    while (current.length < start + length) {
        ++iter
        current = current + current.substring(iter, iter + iter).reversed()
    }

    println(current.substring(start, start + length))
}
