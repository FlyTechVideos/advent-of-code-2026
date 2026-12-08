package day6

import InputReader
import kotlin.collections.mutableSetOf
import kotlin.math.sqrt

class Day6 {

    private val test = false
    private val input = InputReader.readInput(6, test = test)
    private val map = HashMap<Int, MutableSet<Int>>()

    private val matrix: Array<Array<Int>>
    private val coordinates = HashMap<Int, Pair<Int, Int>>()

    init {
        parseInput()
        matrix = Array(sqrt(map.size.toDouble()).toInt()) {
            Array(sqrt(map.size.toDouble()).toInt()) { -1 }
        }
    }

    fun solve1() {
        val topLeftCorner = map.entries.find { it.value.size == 2 }!!.key
        fillMatrix(0, topLeftCorner)

        val median = matrix.size / 2
        println(matrix[median][median])
    }

    private fun fillMatrix(row: Int, firstNode: Int) {
        if (row >= matrix.size) {
            return
        }
        matrix[row][0] = firstNode
        coordinates[firstNode] = Pair(row, 0)

        val adjacents = map[firstNode]!!
        val unusedAdjacents = if (row == 0) adjacents else adjacents - matrix[row - 1][0]

        when (row) {
            0 -> {
                fillMatrixRow(0, 1, firstNode, unusedAdjacents.first())
                fillMatrix(1, unusedAdjacents.last())
            }
            matrix.size - 1 -> {
                fillMatrixRow(row, 1, firstNode, unusedAdjacents.first())
            }
            else -> {
                val nextRight = unusedAdjacents.find { map[it]!!.size == 4 }!!
                val nextDown = unusedAdjacents.find { map[it]!!.size < 4 }!!

                fillMatrixRow(row, 1, firstNode, nextRight)
                fillMatrix(row + 1, nextDown)
            }
        }
    }

    private fun fillMatrixRow(row: Int, column: Int, leftNode: Int, currentNode: Int) {
        matrix[row][column] = currentNode
        coordinates[currentNode] = Pair(row, column)

        val adjacents = map[currentNode]!! - leftNode

        val nextNode = if (column == matrix.size - 1) {
            null
        } else if (row == 0) {
            adjacents.find { map[it]!!.size <= 3 }
        } else {
            adjacents.find {
                it != matrix[row - 1][column] && map[it]!!.contains(matrix[row - 1][column + 1])
            }
        }

        if (nextNode == null) {
            return
        }

        fillMatrixRow(row, column + 1, currentNode, nextNode)
    }

    private fun parseInput() {
        input.forEach { line ->
            val split = line.split("-")
            val node = split[0].toInt()
            val set = split[1].split(",").map { it.toInt() }.toMutableSet()
            map.getOrPut(node) { mutableSetOf() }.addAll(set)
            set.forEach {
                map.getOrPut(it) { mutableSetOf() }.add(node)
            }
        }
    }

    fun solve2() {
        solve1() // needed to prefill the coordinate list

        val (c1, _, _) = if (test) {
            Triple(
                Pair(11, 20),
                Pair(10, 22),
                Pair(12, 20),
            )
            throw Error("not implemented for test, see comment below - also, test has no 2026 node")
        } else {
            Triple(
                Pair(47, 30),
                Pair(29, 59),
                Pair(56, 35),
            )
        }
        // technically the field might need rotating/mirroring - but it appears that I already got
        // the correct orientation. for reasons of sleep i will skip the implementation of mirroring/rotating
        val actual1 = coordinates[1]!!
        val actual2026 = coordinates[2026]!!

        val diffFromActual1ToDesired1 = Pair(c1.first - actual1.first, c1.second - actual1.second)
        val desired2026 = Pair(actual2026.first + diffFromActual1ToDesired1.first, actual2026.second + diffFromActual1ToDesired1.second)

        print(desired2026)
    }
}
