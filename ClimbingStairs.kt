fun climbStairs(n: Int): Int {
    if (n <= 2) return n
    var first = 1
    var second = 2
    var ways = 0
    for (i in 3..n) {
        ways = first + second
        first = second
        second = ways
    }
    return ways
}

fun main() {
    val n = 5
    println("Number of ways to climb $n stairs = ${climbStairs(n)}")
}
