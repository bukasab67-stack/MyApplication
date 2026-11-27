#!/usr/bin/env kotlin
fun main(){
    try {
        val numbers = listOf(10, 20, 30)
        val number = numbers[5]
        println(number)
    }catch (e: NumberFormatException){
        println("invalid number")
    }catch (e: IndexOutOfBoundsException){
        println("the index does not exist")
    }
}
