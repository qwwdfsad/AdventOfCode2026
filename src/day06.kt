import kotlin.math.sqrt

fun main() {
//    val input = """7-8
//6-9,8
//1-4,6
//5-7,6,2
//9-2,4
//3-1
//8-3""".split("\n")
    val input = readInput("06")

    val all = HashSet<Int>()
    val edges = HashMap<Int, HashSet<Int>>()
    for (line in input) {
        val (vs, list) = line.split("-")
        val r = vs.toInt()
        val vss = list.split(",").map { it.toInt() }
        all.add(r); all.addAll(vss)
        edges.compute(r) { _, l -> if (l == null) HashSet(vss) else l.addAll(vss).let { l } }
        for (v in vss) {
            edges.compute(v) { _, l ->
                val ll = if (l == null) HashSet<Int>() else l
                ll.add(r)
                ll
            }
        }
    }
    println(all.size)
    val dim = sqrt(all.size.toDouble()).toInt()
    require(dim * dim == all.size)
    val corners = edges.entries.filter { it.value.size == 2 }
    require(corners.size == 4)
    val targetDist = dim / 2 + dim / 2
    val cnt = HashMap<Int, Int>()
    fun bfs(v: Int) {
        val visited = HashSet<Int>()
        val queue = ArrayDeque<Pair<Int, Int>>()
        queue.add(v to 0)
        while (queue.isNotEmpty()) {
            val (e, l) = queue.removeFirst()
            if (!visited.add(e)) continue
            if (l == targetDist) {
                cnt.compute(e) { _, v -> if (v == null) 1 else v + 1 }
            }
            val neighbours = edges.getValue(e).filter { it !in visited }
            for (i in neighbours) {
                queue.addLast(i to (l + 1))
            }
        }
    }

    for (corner in corners) {
        bfs(corner.key)
    }
    println(cnt.entries.single { it.value == 4 })
}
