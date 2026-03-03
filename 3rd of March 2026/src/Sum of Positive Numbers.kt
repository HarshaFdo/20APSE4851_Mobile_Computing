fun main() {
    val numbers = listOf(20, -5, 15, -10, 30, -2, 25, -8, -25, 40)
    var sum = 0

    for (number in numbers) {
        if (number > 0) {
            sum += number
        }
    }

    println("Sum of positive numbers: $sum")
}