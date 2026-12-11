private typealias K = Triple<Long, Long, Int>

fun main() {
    val lines = readInput("11").map { it.removePrefix("acc = ") }
    val dp = HashMap<K, Long>()
    val target = 2026

    fun applyOp(split: List<String>, s: Long, e: Long): Pair<Long, Long> {
        if (split[1] == "+") {
            val d = split[2].toLong()
            return s + d to e + d
        }
        val d = split[0].toLong()
        return d - e to d - s
    }

    fun findAll(start: Long, end: Long, i: Int): Long {
        val key = K(start, end, i)
        if (key in dp) {
            return dp.getValue(key)
        }

        if (i == lines.size) {
            return if (target in start..end) 1 else 0
        }

        val split = lines[i].split(" ")
        if (split.size == 3) {
            val (s, e) = applyOp(split, start, end)
            val result = findAll(s, e, i + 1)
            dp[key] = result
            return result
        }

        var result = 0L
        val lt = split[5] == "<"
        val v = split[6].toLong()
        if (lt) {
            when {
                v in start..end -> {
                    // 0..10, x +/- k, if x < 5
                    // 0..10 -> 0..5 + apply op
                    // 5..10 -> no apply
                    val (s, e) = applyOp(split, start, v - 1)
                    result += findAll(s, e, i + 1)
                    result += findAll(v, end, i + 1)
                }

                v > end -> {
                    // 0..5, x +/- k, if x < 100
                    val (s, e) = applyOp(split, start, end)
                    result += findAll(s, e, i + 1)
                }

                v <= start -> {
                    // Do nothing
                    result += findAll(start, end, i + 1)
                }
            }
        } else {
            when {
                v in start..end -> {
                    // 0..10, x +/- k, if x > 5
                    // 0..10 -> 0..5
                    // 5..10  + apply op
                    // -> [0..5]
                    val (s, e) = applyOp(split, v + 1, end)
                    result += findAll(s, e, i + 1)
                    result += findAll(start, v, i + 1)
                }

                v >= end -> {
                    // Do nothing
                    result += findAll(start, end, i + 1)
                }

                v < start -> {
                    // 0..5, x +/- k, if x > 100
                    val (s, e) = applyOp(split, start, end)
                    result += findAll(s, e, i + 1)
                }

                else -> error("")
            }
        }

        dp[key] = result
        return result
    }

    println(findAll(Long.MIN_VALUE / 2, Long.MAX_VALUE / 2, 0))
}
