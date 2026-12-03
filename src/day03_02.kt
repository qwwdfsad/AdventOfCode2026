fun main() {
    val grid = readInput("03").map { it.toCharArray() }
    var result = 0
    for (y in 0 until grid.size - 1) {
        for (x in 0 until grid[0].size - 1) {
            // x + side < maxX
            for (side in 1 until minOf(grid[0].size - x, grid.size - y)) {
                //  y + r < h
                //  y + r + side < h -> r < h - y - side
                //  x - r >= 0 -> r <= x
                for (rotate in 0..minOf(grid.size - y - side - 1, x)) {
                    if (grid[y][x] == '#' && // ul
                        grid[y + rotate][x + side] == '#' && // ur
                        grid[y + side + rotate][x + side - rotate] == '#' && // lr
                        grid[y + side][x - rotate] == '#' // ll
                    ) {
                        ++result
                    }
                }
            }
        }
    }
    println(result)
}
