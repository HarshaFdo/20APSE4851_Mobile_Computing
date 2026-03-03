fun main() {
    val numbers = listOf(1, 2, 3, 4, 5, 2, 3, 6, 7, 8, 9, 10)
    val distinctNumbers = numbers.toSet().toList()

    println("List without duplicates: $distinctNumbers")
}