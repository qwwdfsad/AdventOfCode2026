fun main() {
    val input = "[9] [3] [0->4] [/3] [*6] [bksp] [*9] [oct] [1->9]"
        .split(" ").map { it.drop(1).dropLast(1) }
    var state = "0"
    val answer = HashSet<String>()

    fun apply(op: String) {
        state = when {
            op == "oct" -> Integer.toOctalString(state.toInt())
            op == "bksp" -> if (state.length == 1) "0" else state.dropLast(1)
            op.startsWith("/") -> (state.toInt() / op.drop(1).toInt()).toString()
            op.startsWith("*") -> (state.toInt() * op.drop(1).toInt()).toString()
            op.contains("->") -> state.replace(op.first(), op.last())
            else -> if (state == "0") op else state + op
        }
    }

    for (i1 in input) {
        for (i2 in input) {
            for (i3 in input) {
                state = "0"
                apply(i1)
                apply(i2)
                apply(i3)
                answer.add(state)
            }
        }
    }
    println(answer.sumOf { it.toInt() })
}
