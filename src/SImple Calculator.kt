import java.util.*

fun main() {
    println("=== Simple Calculator ===")
    println("Enter first number:")
    val num1 = readLine()?.toDoubleOrNull()

    println("Enter operator (+, -, *, /):")
    val operator = readLine()

    println("Enter second number:")
    val num2 = readLine()?.toDoubleOrNull()

    // Validate inputs
    if (num1 == null || num2 == null || operator == null) {
        println("Invalid input! Please enter valid numbers and operator.")
        return
    }

    // Calculate result using when statement
    val result = when (operator) {
        "+" -> {
            num1 + num2
        }
        "-" -> {
            num1 - num2
        }
        "*" -> {
            num1 * num2
        }
        "/" -> {
            if (num2 != 0.0) {
                num1 / num2
            } else {
                println("Error: Division by zero!")
                return
            }
        }
        else -> {
            println("Error: Invalid operator! Use +, -, *, or /")
            return
        }
    }

    // Display result
    println("\nResult: $num1 $operator $num2 = $result")
}