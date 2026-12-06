package day2

import InputReader

class Day2 {

    private val input = InputReader.readInput(2, test = false)[0]
    private val pattern = "roygbv"
    private val patternIndices = pattern.mapIndexed { index, it -> Pair(it, index) }
        .associate { it }

    fun solve1() {
        var currentIndex = 0
        var currentDistance = 0

        input.forEach { c ->
            val distance = Math.floorMod(patternIndices[c]!! - currentIndex, pattern.length)
            currentIndex = (currentIndex + distance) % pattern.length
            currentDistance += if (distance == 0) pattern.length else distance
        }

        println(currentDistance)
    }

    fun solve2() {
        var currentIndex = 0
        var currentDistance = 0

        val instructionCounts = input.trim().split("")
            .drop(1)
            .dropLast(1)
            .groupingBy { it }
            .eachCount()
            .mapKeys { it.key[0] }
            .toMutableMap()

        while (instructionCounts.isNotEmpty()) {
            val instructionPriority = pattern.reversed().rotate(pattern.length - currentIndex - 1)
            val instruction = instructionPriority.find { (instructionCounts[it] ?: 0) > 0 }!!

            val distance = Math.floorMod(patternIndices[instruction]!! - currentIndex, pattern.length)
            currentIndex = (currentIndex + distance) % pattern.length
            currentDistance += if (distance == 0) pattern.length else distance

            instructionCounts[instruction] = instructionCounts[instruction]!! - 1
            if (instructionCounts[instruction] == 0) {
                instructionCounts.remove(instruction)
            }
        }

        println(currentDistance)
    }

    private fun String.rotate(count: Int): String {
        return this.substring(count, this.length) + this.substring(0, count)
    }
}
