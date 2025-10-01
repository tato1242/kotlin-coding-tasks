fun minCoins(amount: Int): Int {
    val coins = intArrayOf(50, 20, 10, 5, 1)
    var remaining = amount
    var count = 0

    for (coin in coins) {
        count += remaining / coin
        remaining %= coin
    }
    return count
}

fun main() {
    val amount = 93
    println("Minimum coins needed for $amount = ${minCoins(amount)}")
}
