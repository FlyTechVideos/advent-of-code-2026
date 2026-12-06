package day1

import InputReader

class Day1 {

    private val input = InputReader.readIntLineInput(1, test = false)

    fun solve1() {
        println(
            input.fold(HashMap<Int, Int>()) { map, line ->
                map[line] = (map[line] ?: 0) + 1
                map
            }
                .entries
                .sortedByDescending { it.value }
                .take(3)
                .map { it.key }
                .reduce { acc, i -> acc * i }
        )
    }

    fun solve2() {
        println(
            input.fold(HashMap<Int, Int>()) { map, line ->
                map[line] = (map[line] ?: 0) + 1
                map
            }
                .entries
                .sortedByDescending { it.value }
                .takeLast(3)
                .map { it.key }
                .reduce { acc, i -> acc * i }
        )
    }

}
