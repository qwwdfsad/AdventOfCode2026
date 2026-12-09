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

    val dirs = listOf(0 to -1, 0 to 1, -1 to 0, 1 to 0)
    val forced = mapOf(
        dirs[0] to setOf('-', 'F', 'L'),
        dirs[1] to setOf('-', '7', 'J'),
        dirs[2] to setOf('|', '7', 'F'),
        dirs[3] to setOf('|', 'J', 'L'),
    )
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
                    if (e == '.') allowed.add(-dy to -dx)
                }
                val pick = if (must.size == 2) must else if (allowed.size == 2) allowed else continue
                input[y][x] = forced.getValue(pick[0]).intersect(forced.getValue(pick[1])).single()
                changed = true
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
        println(it)
    }

    println(r)
}
