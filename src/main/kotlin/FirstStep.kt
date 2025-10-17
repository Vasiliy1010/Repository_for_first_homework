package ru.labs.hm1

import java.util.Scanner

fun main(){
    val scanner = Scanner(System.`in`)
    val number = scanner.nextInt()
    for(i in 1..number){
        for(j in 1..number){
            if(i == j) print("X")
            else print(".")
        }
        println()
    }

}

