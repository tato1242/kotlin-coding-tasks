fun isPalindrome(s: String): Boolean {
    val cleaned = s.filter { it.isLetterOrDigit() }.lowercase()
    return cleaned == cleaned.reversed()
}

fun main() {
    val input = "A man a plan a canal Panama"
    println("Is Palindrome: ${isPalindrome(input)}")
}
