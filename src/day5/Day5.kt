package day5

import InputReader

class Day5 {

    private val input = InputReader.readInput(5, test = false)[0]
        .split(" ")
        .map { Command.parse(it) }

    @Suppress("unused")
    fun solve1Stupidly() {
        val set = HashSet<Long>()
        input.forEach { c1 ->
            input.forEach { c2 ->
                input.forEach { c3 ->
                    set.add(c1.apply(c2.apply(c3.apply(0))))
                }
            }
        }
        println(set.sum())
    }

    fun solve1() {
        val set = HashSet<Long>()
        set.add(0)

        repeat(3) {
            HashSet(set).forEach { n ->
                input.forEach { c ->
                    val new = c.apply(n)
                    if (!set.contains(new)) {
                        set.add(new)
                    }
                }
            }
        }
        println(set.sum())
    }

    fun solve2() {
        val workingSet = HashSet<Long>()
        val finalSet = HashSet<Long>()

        workingSet.add(0)

        while (workingSet.isNotEmpty()) {
            val addToWorkingSet = HashSet<Long>()
            workingSet.forEach { n ->
                finalSet.add(n)
                input.forEach { c ->
                    val new = c.apply(n)
                    if (new <= 9999 && !finalSet.contains(new)) {
                        addToWorkingSet.add(new)
                    }
                }
            }
            workingSet.clear()
            workingSet.addAll(addToWorkingSet)
            addToWorkingSet.clear()
        }
        println(finalSet.sum())
    }

    abstract class Command {
        companion object {
            fun parse(raw: String): Command {
                val content = raw.drop(1).dropLast(1)
                if (content.startsWith("*")) {
                    return Mult(content.substring(1).toLong())
                } else if (content.startsWith("/")) {
                    return Div(content.substring(1).toLong())
                } else if (content.length == 1) {
                    return Append(content.toLong())
                } else if (content == "oct") {
                    return Oct()
                } else if (content == "bksp") {
                    return Bksp()
                } else if (content.substring(1, 3) == "->") {
                    val split = content.split("->")
                    return Replace(split[0], split[1])
                } else {
                    throw IllegalArgumentException("Unknown command $raw")
                }
            }
        }

        abstract fun apply(value: Long): Long
    }

    class Mult(val operand: Long) : Command() {
        override fun apply(value: Long): Long = value * operand
    }

    class Div(val operand: Long) : Command() {
        override fun apply(value: Long): Long = value / operand
    }

    class Replace(val from: String, val to: String) : Command() {
        override fun apply(value: Long): Long = value.toString().replace(from, to).toLong()
    }

    class Append(val operand: Long) : Command() {
        override fun apply(value: Long): Long = if (value == 0L) operand else (value.toString() + operand).toLong()
    }

    class Oct : Command() {
        override fun apply(value: Long): Long = value.toString(8).toLong()
    }

    class Bksp : Command() {
        override fun apply(value: Long): Long {
            if (value <= 9) {
                return 0
            }
            return value.toString().dropLast(1).toLong()
        }
    }
}
