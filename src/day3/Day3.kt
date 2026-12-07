package day3

import InputReader
import kotlin.math.max
import kotlin.math.min

class Day3 {

    private val input = InputReader.readInput(3, test = false)
    private val map = input.map { it.trim().split("").drop(1).dropLast(1) }
    private val ySize = map.size
    private val xSize = map[0].size
    private val size = min(xSize, ySize)

    fun solve1() {
        var squares = 0
        map.forEachIndexed { y, arr ->
            arr.indices.forEach { x ->
                if (map[y][x] == "#") {
                    val offsets = 1..<(size - max(x, y))
                    offsets.forEach { offset ->
                        if (map[y][x] == "#" && map[y + offset][x] == "#" && map[y][x + offset] == "#" && map[y + offset][x + offset] == "#") {
                            squares++
                        }
                    }
                }
            }
        }
        println(squares)
    }

    fun solve2() {
        var squares = 0
        map.forEachIndexed { y, arr ->
            arr.indices.forEach { x ->
                if (map[y][x] == "#") {
                    val squareSizes = 1..<(size - min(x, y))
                    squareSizes.forEach { size ->
                        val xOffsetRange = 1..size
                        val yOffsetRange = (size - 1) downTo 0

                        val offsets = xOffsetRange zip yOffsetRange
                        squares += offsets.count { (xOffset, yOffset) ->
                            try {
                                map[y][x] == "#" &&
                                        map[y + yOffset][x + xOffset] == "#" &&
                                        map[y + xOffset][x - yOffset] == "#" &&
                                        map[y + size][x + (xOffset - yOffset)] == "#"
                            } catch (_: IndexOutOfBoundsException) {
                                false
                            }
                        }
                    }
                }
            }
        }
        println(squares)
    }
}
