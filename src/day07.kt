fun main() {
//    val input = """
//        A is at 10606,13707
//        B is +17,-161 from A
//        C is -91,+60 from D
//        E is at 10379,13888
//        G is +0,-0 from H
//        SHOVEL is between F and C
//        F is at 9960,13817
//        D is between E and B
//    """.trimIndent().split("\n")
    val input = readInput("07")

    data class Point(val x: Int, val y: Int)

    val coords = HashMap<String, Point>()
    val coordR = Regex("([A-Z]+) is at ([-+\\d]+),([-+\\d]+)")
    val atR = Regex("([A-Z]+) is ([-+\\d]+),([-+\\d]+) from ([A-Z]+)")
    val betweenR = Regex("([A-Z]+) is between ([A-Z]+) and ([A-Z]+)")

    var leftover = input.filter {
        val gv = coordR.matchEntire(it)?.groupValues
        if (gv == null) true
        else {
            coords[gv[1]] = Point(gv[2].toInt(), gv[3].toInt())
            false
        }
    }

    while ("SHOVEL" !in coords) {
        val newCopy = ArrayList<String>()
        for (input in leftover) {
            // atR
            var gv = atR.matchEntire(input)?.groupValues
            if (gv != null) {
                val from = gv[4]
                if (from in coords) {
                    val p = coords.getValue(from)
                    val newP = Point(p.x + gv[2].toInt(), p.y + gv[3].toInt())
                    coords[gv[1]] = newP
                } else {
                    newCopy += input
                }
            } else {
                gv = betweenR.matchEntire(input)!!.groupValues
                val id = gv[1]
                val a = gv[2]
                val b = gv[3]
                if (a !in coords || b !in coords) {
                    newCopy += input
                } else {
                    val p1 = coords.getValue(a)
                    val p2 = coords.getValue(b)
                    coords[id] = Point((p1.x + p2.x) / 2, (p1.y + p2.y) / 2)
                }
            }
        }
        leftover = newCopy
    }

    println(coords)
    println(coords["SHOVEL"])
}
