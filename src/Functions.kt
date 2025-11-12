//1. Inbuilt Functions/Standard Library Function - Already exist
fun main() {
    var result = Math.sqrt(144.0)
    println("The squareroot is $result")

    var number = Math.round(56.89)
    println("The output is $number")
    println()

    day()//Calling a function
    student("Mark Doe", 23, "MIT")
    student("Anne", 42, "DataScience")
println()

    add(45,90)
    add(60,70)
}

//2. User -Defined Functions
fun day(){
    println("Today is Wednesday")
}

//Parameters/Variables and Arguments/Values
fun student(name:String, age:Int, course:String){
    println("Name: $name, Age:$age, Course:$course")
}

fun add(num1:Int, num2:Int){
    println(num1 + num2)

}