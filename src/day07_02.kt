import kotlin.math.abs
import kotlin.math.roundToInt

data class Point(val x: Int, val y: Int)

sealed class Coord(val id: String) {
    class At(id: String, val p: Point) : Coord(id)
    class Offset(id: String, val from: String, val p: Point) : Coord(id)
    class Between(id: String, val a: String, val b: String) : Coord(id)
}

fun main() {
    val coordR = Regex("([A-Z]+) is at ([-+\\d]+),([-+\\d]+)")
    val atR = Regex("([A-Z]+) is ([-+\\d]+),([-+\\d]+) from ([A-Z]+)")
    val betweenR = Regex("([A-Z]+) is between ([A-Z]+) and ([A-Z]+)")
    val input = readInput("07").map { line ->
        if (coordR.matches(line)) {
            val gv = coordR.matchEntire(line)!!.groupValues
            Coord.At(gv[1], Point(gv[2].toInt(), gv[3].toInt()))
        } else if (atR.matches(line)) {
            val gv = atR.matchEntire(line)!!.groupValues
            Coord.Offset(gv[1], gv[4], Point(gv[2].toInt(), gv[3].toInt()))
        } else {
            val gv = betweenR.matchEntire(line)!!.groupValues
            Coord.Between(gv[1], gv[2], gv[3])
        }
    }

    val ids = input.flatMap {
        when (it) {
            is Coord.Between -> setOf(it.id, it.a, it.b)
            is Coord.At -> setOf(it.id)
            is Coord.Offset -> setOf(it.id, it.from)
        }
    }.distinct().sortedBy { it == "X" }
    val idx = ids.withIndex().associate { it.value to it.index }
    val n = ids.size

    val m = input.map {
        val row = DoubleArray(n + 2)
        when (it) {
            is Coord.At -> {
                row[idx.getValue(it.id)] += 1.0
                row[n] = it.p.x.toDouble()
                row[n + 1] = it.p.y.toDouble()
            }
            is Coord.Offset -> {
                row[idx.getValue(it.id)] += 1.0
                row[idx.getValue(it.from)] -= 1.0
                row[n] = it.p.x.toDouble()
                row[n + 1] = it.p.y.toDouble()
            }
            is Coord.Between -> {
                row[idx.getValue(it.id)] += 2.0
                row[idx.getValue(it.a)] -= 1.0
                row[idx.getValue(it.b)] -= 1.0
            }
        }
        row
    }.toMutableList()

    val eps = 1e-9
    var rows = 0
    // i-th column ~ x_i, 'X' -- last column
    for (column in 0 until n) {
        val rowWithX_i = (rows until m.size).maxByOrNull {
            abs(m[it][column])
        } ?: break
        // no x_i -- nothing to do
        if (abs(m[rowWithX_i][column]) == 0.0) continue
        m[rows] = m[rowWithX_i].also { m[rowWithX_i] = m[rows] }

        val coeffs = m[rows]
        for (i in rows + 1 until m.size) {
            val row = m[i]
            val ratio = row[column] / coeffs[column]
            for (j in column until n + 2) row[j] -= coeffs[j] * ratio
        }
        rows++
    }

    val x = m.last()
    println(Point((x[n] / x[n - 1]).toInt(), (x[n + 1] / x[n - 1]).toInt()))
}
