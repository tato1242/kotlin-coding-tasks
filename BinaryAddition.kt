fun addBinary(a: String, b: String): String {
    val result = StringBuilder()
    var i = a.length - 1
    var j = b.length - 1
    var carry = 0

    while (i >= 0 || j >= 0 || carry > 0) {
        val sum = (if (i >= 0) a[i--] - '0' else 0) +
                  (if (j >= 0) b[j--] - '0' else 0) + carry
        result.append(sum % 2)
        carry = sum / 2
    }
    return result.reverse().toString()
}

fun main() {
    val a = "1010"
    val b = "1011"
    println("Binary Sum of $a + $b = ${addBinary(a, b)}")
}
