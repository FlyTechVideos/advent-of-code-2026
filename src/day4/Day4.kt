package day4

import InputReader

class Day4 {

    private val input = InputReader.readInput(4, test = false)

    fun solve1() {
        val sum = input
            .sumOf { countRequiredInstructions(it) }

        println(sum)
    }

    private fun countRequiredInstructions(rawCode: String): Int {
        val barcode = rawCode.trim { c -> c == '?' }
        if (barcode.length <= 1) {
            return 1
        }

        val lengths = 1..<barcode.length
        for (length in lengths) {
            val chunks = barcode.chunked(length)
            if (chunks.all { c1 -> chunks.all { c2 -> c1 eq c2 } }) {
                return length
            }
        }
        return barcode.length
    }

    private infix fun String.eq(other: String): Boolean {
        // we ignore length because cut off leftovers are accepted (e.g. rgbrgbr -> the leftover r)
        return this == other || this.zip(other).all { (a, b) -> a == b || a == '?' || b == '?' }
    }

    fun solve2() {
        println(countRequiredInstructions(input.joinToString("")))
    }

}
