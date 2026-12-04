fun main() {
    val lines = readInput("04")
//    val lines = """rgbrgbrgbr
//?rv
//o??v???y
//??bg?v??
//??b?????
//???""".lines()
    var result = 0

//  3  rgbrgbrgbr
//  2  ?rv
//  5  o??v???y
//  4  ??bg?v??
//  1  ??b?????
//  1  ???

    for (line in lines) {
        result += solve(line)
    }

    println(result)
    println("Part 2")
    println(solve(lines.joinToString(separator = "")))
}

private fun solve(line: String): Int {
    loop@ for (pr in 1 until line.length)  {
        val prefix = line.substring(0, pr).toCharArray()
        for (i in line.indices) {
            // ? == ?
            // ? == a
            // a == ?
            // a == a
            if (prefix[i % pr] == '?') {
                if (line[i] == '?') continue
                prefix[i % pr] = line[i]
                continue
            } else if (line[i] == '?') {
                continue
            } else if (line[i] != prefix[i % pr]) {
                continue@loop
            }
        }
        return pr
    }
    return line.length
}
