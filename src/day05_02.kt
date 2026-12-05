fun main() {
    val input = "[9] [3] [0->4] [/3] [*6] [bksp] [*9] [oct] [1->9]"
        .split(" ").map { it.drop(1).dropLast(1) }

    fun String.apply(op: String): String {
        val r = when {
            op == "oct" -> Integer.toOctalString(toInt())
            op == "bksp" -> if (length == 1) "0" else dropLast(1)
            op.startsWith("/") -> (toInt() / op.drop(1).toInt()).toString()
            op.startsWith("*") -> (toInt() * op.drop(1).toInt()).toString()
            op.contains("->") -> replace(op.first(), op.last())
            else -> if (this == "0") op else this + op
        }
        return if (r.length > 4) this else r
    }

    val observed = HashSet<String>()
    val queue = ArrayDeque<String>()
    queue.add("0")
    while (queue.isNotEmpty()) {
        val state = queue.removeLast()
        if (!observed.add(state)) continue
        for (i in input) {
            queue.add(state.apply(i))
        }
    }

    println(observed.sumOf { it.toLong() })
}
