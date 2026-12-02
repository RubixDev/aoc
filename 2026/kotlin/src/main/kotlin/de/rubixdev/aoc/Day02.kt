package de.rubixdev.aoc

fun day2(input: String): Day = sequence {
    val example = "vrvbvg"
//    val input = example.toList()
    val input = input.trim().toList()

    yield(null)
    yield(part1(input))
    yield(part2(input))
}

private val ORDER = "roygbv".toList()
private fun part1(input: List<Char>): Int = input.asSequence()
    .let { sequenceOf('r') + it } // we start at r
    .windowed(2)
    .sumOf { (pos, move) ->
        (ORDER.indexOf(move) - ORDER.indexOf(pos) - 1).mod(ORDER.size) + 1
    }

private fun part2(input: List<Char>): Int {
    val counts = input.groupingBy { it }.eachCount()
    return "rvbgyo".toList()
        .dropLastWhile { it !in counts }
        .sumOf { counts.getOrDefault(it, 0) * 6 - 1 } + 1
}
