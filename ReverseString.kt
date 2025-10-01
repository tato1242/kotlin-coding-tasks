fun reverseString(s: String): String {
    return s.reversed()
}

fun main() {
    val input = "android"
    println("Original: $input")
    println("Reversed: ${reverseString(input)}")
}
