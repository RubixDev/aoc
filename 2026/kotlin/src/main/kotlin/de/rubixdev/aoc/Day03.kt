package de.rubixdev.aoc

fun day3(input: String): Day = sequence {
    val example = """
        #.#.#
        .....
        #.#.#
        .....
        #.#.#
    """.trimIndent()
//    val input = example.lines()
    val input = input.lines()
        .map { line -> line.map { it == '#' } }

    yield(null)
    yield(part1(input))
    yield(part2(input))
}

private fun List<List<*>>.allSquares() = indices
    .drop(1).map { it - 1 } // IntRanges don't have dropLast
    .flatMap { y ->
        first()
            .indices
            .drop(1).map { it - 1 }
            .flatMap { x ->
                generateSequence(1) { it + 1 }
                    .map { (x by y) to ((x + it) by (y + it)) }
                    .takeWhile { it.second.isInBounds(this) }
            }
    }

private fun part1(input: List<List<Boolean>>): Int = input
    .allSquares()
    .count { (a, b) ->
        input[a] && input[b] && input[a.x by b.y] && input[b.x by a.y]
    }

private fun part2(input: List<List<Boolean>>): Int = input
    .allSquares()
    .sumOf { (a, b) ->
        (0..<b.x - a.x).count { d ->
            input[(a.x + d) by a.y] &&
                input[(b.x - d) by b.y] &&
                input[a.x by (b.y - d)] &&
                input[b.x by (a.y + d)]
        }
    }
