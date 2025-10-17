package ru.labs.hm1

import java.util.Scanner

fun main() {
    print("Enter field size > ")
    val scanner = Scanner(System.`in`)
    val size = scanner.nextInt();

    val array = Array(size) { Array (size) { "." } }
    val display = Array(size) { Array(size) { "." } }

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
                    display[i][j] = "$count"
                }
            }
        }
    }

    fun printDisplay() {
        println(" |123456789|")
        println("-|---------|")
        for (i in 0..display.size - 1) {
            print("${i + 1}|")
            for (j in 0..display[i].size - 1) {
                print(display[i][j])
            }
            println("|")
        }
        println("-|---------|")
    }

    fun checkWin(): Boolean {
        var correctMarks = 0
        var totalMarks = 0
        for (i in 0..array.size - 1) {
            for (j in 0..array[i].size - 1) {
                if (display[i][j] == "*") {
                    totalMarks++
                    if (array[i][j] == "X") {
                        correctMarks++
                    }
                }
            }
        }
        return (correctMarks == mineCount) && (totalMarks == mineCount)
    }

    while (true) {
        printDisplay()
        print("Set/delete mine marks (x and y coordinates): > ")
        val x = scanner.nextInt()
        val y = scanner.nextInt()

        val i = y - 1
        val j = x - 1

        if (i < 0 || i >= size || j < 0 || j >= size) {
            println("Invalid coordinates!")
            continue
        }

        if (display[i][j] == "*") {
            display[i][j] = "."
        } else {
            if (array[i][j] != "." && array[i][j] != "X") {
                println("There is a number here!")
                continue
            }
            display[i][j] = "*"
        }

        if (checkWin()) {
            printDisplay()
            println("Congratulations! You found all the mines!")
            break
        }
    }
}