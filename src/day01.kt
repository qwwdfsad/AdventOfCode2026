import kotlin.io.path.Path
import kotlin.io.path.readLines


fun readInput(day: String): List<String> = Path("input/day$day.txt").readLines()

fun main() {
    val lines = readInput("01")
    val r = lines
        .map { it.toLong() }
        .groupingBy { it }
        .eachCount()
        .toList()
        .sortedByDescending { it.second }
        .take(3)
        .fold(1L) { acc, pair -> acc * pair.first }
    println(r)
}
