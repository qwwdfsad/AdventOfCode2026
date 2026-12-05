fun main() {
    val input = "[9] [3] [0->4] [/3] [*6] [bksp] [*9] [oct] [1->9]"
        .split(" ").map { it.drop(1).dropLast(1) }
    val answer = HashSet<String>()

    fun apply(state: String, op: String) = when {
        op == "oct" -> Integer.toOctalString(state.toInt())
        op == "bksp" -> if (state.length == 1) "0" else state.dropLast(1)
        op.startsWith("/") -> (state.toInt() / op.drop(1).toInt()).toString()
        op.startsWith("*") -> (state.toInt() * op.drop(1).toInt()).toString()
        op.contains("->") -> state.replace(op.first(), op.last())
        else -> if (state == "0") op else state + op
    }

    fun solve(state: String, depth: Int) {
        for (i in input) {
            val ns = apply(state, i)
            if (depth == 0) answer.add(ns)
            else solve(ns, depth - 1)
        }
    }

    solve("0", 2)
    println(answer.sumOf { it.toInt() })
}
