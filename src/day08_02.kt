import java.math.BigInteger


fun main() {
    """
        Seed: tgvndjps
        Password start: 1404
        Password length: 16
    """
    """
        Seed: abcde
        Password start: 60
        Password length: 8
    """

    val start = 1404L + 100000000000000L
    val length = 16L

    val seed = "_tgvndjps"

    fun iterationOf(i: Long): Long {
        val bi = BigInteger.ONE + BigInteger.valueOf(8).multiply(BigInteger.valueOf(i - seed.length))
        val bi2 = BigInteger.valueOf(-1).add(bi.sqrt()).divide(BigInteger.valueOf(2))
        return bi2.toLong() + 1 // at this iteration the start + ith is computable
    }

    for (i in 0 until length) {
        var idx = start + i

        while (idx >= seed.length) {
            val iteration = iterationOf(idx)
            val lengthBefore = seed.length + iteration * (iteration - 1) / 2
            val relIdx = (iteration - 1 - (idx - lengthBefore))
            idx = iteration + relIdx
        }
        print(seed[idx.toInt()])
    }
}
