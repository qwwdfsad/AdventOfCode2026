
fun main() {
    val grid = readInput("03").map { it.toCharArray() }
    var result = 0
    for (y in 0 until grid.size - 1) {
        for (x in 0 until grid[0].size - 1) {
            // x + side < maxX
            for (side in 1 until minOf(grid[0].size - x, grid.size - y)) {
                if (grid[y][x] == '#' && // ul
                    grid[y][x + side] == '#' && // ur
                    grid[y + side][x + side] == '#' && // lr
                    grid[y + side][x] == '#' // ll
                ) {
                    ++result
                }
            }
        }
    }
    println(result)
}
