import kotlin.collections.setOf

//package day09


class DSU(height: Int, private val width: Int) {
    private val parent = IntArray(height * width) { it }

    private fun get(idx: Int): Int {
        if (parent[idx] == idx) return idx
        val answer = get(parent[idx])
        parent[idx] = answer
        return answer
    }

    // points are (y, x), same as dirs
    fun get(p: Pair<Int, Int>): Int = get(p.first * width + p.second)

    fun union(a: Pair<Int, Int>, b: Pair<Int, Int>) {
        parent[get(a)] = get(b)
    }
}

private val dirs = listOf(0 to -1, 0 to 1, -1 to 0, 1 to 0)
private val forced = mapOf(
    dirs[0] to setOf('-', 'F', 'L'),
    dirs[1] to setOf('-', '7', 'J'),
    dirs[2] to setOf('|', '7', 'F'),
    dirs[3] to setOf('|', 'J', 'L'),
)

fun dsu(dsu: DSU, input: List<CharArray>) {
    // left, right, low, up
    val l2d = forced
        .entries
        .flatMap { (dir, l) ->
            l.map { it to dir }
        }.groupBy({ it.first }, { it.second })

    for (y in input.indices) {
        for (x in input[y].indices) {
            val e = input[y][x]
            if (e == '.' || e == '#') continue
            for ((dy, dx) in l2d.getValue(e)) {
                val ny = y - dy
                val nx = x - dx
                if (ny in input.indices && nx in input[y].indices) {
                    dsu.union(y to x, ny to nx)
                }
            }
        }
    }
}

fun main() {

    val input2 = """F7F-.....7
|||F..|L..
..||FJL-..
...LJF-..J
L..7#L..-7
F..JF-.F7|
|F7#L..|||
|||F...JLJ
||||..---7
LJLJL----J
    """.trimIndent().split("\n").map { it.toCharArray() }
    val input = readInput("09").map { it.toCharArray() }

    val dsu = DSU(input.size, input[0].size)
    dsu(dsu, input)

    var dots = input.sumOf { it.count { it == '.' } }
    do {
        // | - F L J 7
        var changed = false
        for (y in input.indices) {
            for (x in input[y].indices) {
                if (input[y][x] != '.') continue
                // left: - F L
                // right: - 7 J
                // upper: | 7 F
                // lower: | J L
                val must = mutableListOf<Pair<Int, Int>>()
                val allowed = mutableListOf<Pair<Int, Int>>()
                // answer: must == 2 || must + allowed == 2
                for ((dy, dx) in dirs) {
                    val ny = dy + y;
                    val nx = dx + x
                    val e = input.getOrNull(ny)?.getOrNull(nx) ?: '#'
                    if (e in forced.getValue(dy to dx)) {
                        must.add(-dy to -dx)
                        allowed.add(-dy to -dx)
                    }
                    if (e == '.' && (dsu.get(y to x) != dsu.get(ny to nx) || dots <= 2)) {
                        allowed.add(-dy to -dx)
                    }
                }
                val pick = if (must.size == 2) must else if (allowed.size == 2) allowed else continue
                input[y][x] = forced.getValue(pick[0]).intersect(forced.getValue(pick[1])).single()
                for ((py, px) in pick) {
                    dsu.union(y to x, (y - py) to (x - px))
                }
                changed = true
                --dots
            }
        }

    } while (changed)

    val r = input.withIndex().sumOf { (y, arr) ->
        arr.withIndex().sumOf { (x, ch) ->
            val base = when (ch) {
                '|' -> 2
                '-' -> 3
                'F' -> 5
                '7' -> 7
                'L' -> 11
                'J' -> 13
                '.', '#' -> 0
                else -> error(ch)
            }

            base * (1 + y + x * 1000).toLong()
        }
    }

    input.forEach {
        println(it.map {
            when(it) {
                'F' -> '┌'
                '7' -> '┐'
                'J' -> '┘'
                'L' -> '└'
                '.' -> '·'
                '-' -> '─'
                '|' -> '│'
                else -> it
            }
        }.joinToString(""))
    }

    println(r)
}
