package de.rubixdev.aoc

fun day1(input: String): Day = sequence {
    val input = input.lines()
        .map { line -> line.toInt() }
        .groupingBy { it }
        .eachCount()
        .entries

    yield(null)
    yield(part1(input))
    yield(part2(input))
}

private fun part1(input: Collection<Map.Entry<Int, Int>>): Int = input
    .sortedByDescending { it.value }
    .take(3)
    .productOf { it.key }

private fun part2(input: Collection<Map.Entry<Int, Int>>): Int = input
    .sortedBy { it.value }
    .take(3)
    .productOf { it.key }
