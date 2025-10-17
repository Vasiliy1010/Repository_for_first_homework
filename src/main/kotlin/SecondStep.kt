package ru.labs.hm1

import java.util.Scanner

fun main() {
    val array = Array(9) { Array (9) { "." } }

    print("How many mines do you want on the field? > ")
    val scanner = Scanner(System.`in`)
    val mineCount = scanner.nextInt()

    var placed = 0
    while (placed < mineCount) {
        val i = (0..8).random()
        val j = (0..8).random()
        if (array[i][j] != "X") {
            array[i][j] = "X"
            placed++
        }
    }

    for (i in 0..array.size - 1) {
        for (j in 0..array[i].size - 1) {
            print(array[i][j])
        }
        println()
    }

}



