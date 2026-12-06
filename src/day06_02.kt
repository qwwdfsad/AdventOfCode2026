import java.awt.Point
import kotlin.math.abs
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
//    println(all.size)
    val dim = sqrt(all.size.toDouble()).toInt()
    require(dim * dim == all.size)
    val corners = edges.entries.filter { it.value.size == 2 }
    require(corners.size == 4)
    fun bfs(v: Int, target: Int): Int {
        val visited = HashSet<Int>()
        val queue = ArrayDeque<Pair<Int, Int>>()
        queue.add(v to 0)
        while (queue.isNotEmpty()) {
            val (e, l) = queue.removeFirst()
            if (!visited.add(e)) continue
            if (e == target) return l
            val neighbours = edges.getValue(e).filter { it !in visited }
            for (i in neighbours) {
                queue.addLast(i to (l + 1))
            }
        }
        error("")
    }

//    println(bfs(1))
//    println(bfs(2))
//    println(bfs(3))

    // basis: p1-> p2, p1 -> p3
    fun allPoints(p: Pair<Int, Int>, d: Int): Set<Pair<Int, Int>> {
        val candidates = HashSet<Pair<Int, Int>>()
        for (dx in -d..d) {
            val dy = d - abs(dx)
            candidates.add(p.first + dx to p.second + dy)
            candidates.add(p.first + dx to p.second - dy)
        }
        return candidates
    }

    fun solve(id2Coor: Map<Int, Pair<Int, Int>>, target: Int): Pair<Int, Int>? {
        val coords = ArrayList<Set<Pair<Int, Int>>>()
        for ((id, coor) in id2Coor) {
            coords.add(allPoints(coor, bfs(id, target)))
        }
        return coords.reduce { acc, s -> acc.intersect(s) }
            .takeIf { it.size == 1 }?.single()
    }

    // x to y
    val p1 = 47 to 30
    val p2 = 29 to 59
    val p3 = 56 to 35
    val coords = mutableMapOf(1 to p1, 2 to p2, 3 to p3)
    for (i in 4 until dim * dim) {
        val p = solve(coords, i) ?: continue
        coords[i] = p
        val a = solve(coords, 2026)
        if (a != null) {
            println(a)
            break
        }
    }

    println(solve(coords, 2026))
}
