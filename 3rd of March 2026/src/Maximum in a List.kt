fun main() {
    val numbers = listOf(10, 5, 20, 8, 15)

    var maxNumber = numbers[0]
    
    for (number in numbers) {
        if (number > maxNumber) {
            maxNumber = number
        }
    }
    
    println("The largest number is: $maxNumber")
}