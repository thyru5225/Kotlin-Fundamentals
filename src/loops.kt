fun main() {

    //While loop

    var number = 20

    while (number <= 25){
        println("Number : $number")
        number++
    }
    //Program 2 - Decrementing
    println()
    var number2 = 40

    while (number2 >= 35){
        println("Number : $number2")
        number2--
    }
    println()
//Do...while loop
    var num = 1

    do{
        println("Number is $num")
        num++
    }
        while (num <=5)
println()
        //For loop
        for (letter in 'a'..'d')
            println("Letter : $letter")

    println()

    for (x in 46..51)
        println(x)
    println()
    //Break and Continue statement
    for (y in 55..60){
        if (y==58){
            break
        }
        println("Number : $y")
    }


}