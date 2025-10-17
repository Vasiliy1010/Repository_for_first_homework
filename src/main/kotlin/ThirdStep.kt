package ru.labs.hm1

import java.util.Scanner

fun main() {
    print("Enter field size > ")
    val scanner = Scanner(System.`in`)
    val size = scanner.nextInt()

    val array = Array(size) { Array (size) { "." } }

    print("How many mines do you want on the field? > ")
    val scanner1 = Scanner(System.`in`)
    val mineCount = scanner1.nextInt();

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
            if (array[i][j] == ".") {
                var count = 0
                if (i > 0) {
                    if ((j > 0) && (array[i-1][j-1] == "X")) count++
                    if (array[i-1][j] == "X") count++
                    if (j < (size - 1) && array[i-1][j+1] == "X") count++
                }

                if ((j > 0) && (array[i][j-1] == "X")) count++
                if ((j < size - 1) && (array[i][j+1] == "X")) count++

                if (i < (size - 1)) {
                    if ((j > 0) && (array[i+1][j-1] == "X")) count++
                    if (array[i+1][j] == "X") count++
                    if ((j < (size - 1)) && (array[i+1][j+1] == "X")) count++
                }

                if (count > 0) {
                    array[i][j] = "$count"
                }
            }
        }
    }

    for (i in 0..array.size - 1) {
        for (j in 0..array[i].size - 1) {
            print(array[i][j])
        }
        println()
    }
}