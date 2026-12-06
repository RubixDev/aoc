package de.rubixdev.aoc

fun day6(input: String): Day = sequence {
    val example = """
        7-8
        6-9,8
        1-4,6
        5-7,6,2
        9-2,4
        3-1
        8-3
    """.trimIndent()
//    val input = example.lines()
    val input = input.lines()
        .map { line -> line.split('-').toPair() }
        .map { (from, to) -> from.toInt() to to.split(',').map { it.toInt() } }

    yield(null)
    val map = buildMap(input)
    yield(part1(map))
    yield(part2(map))
}

private fun buildMap(input: List<Pair<Int, List<Int>>>): List<List<Int>> {
    val neighbors = input.asSequence()
        .flatMap { (from, to) -> to.asSequence().flatMap { listOf(from to it, it to from) } }
        .groupingBy { it.first }
        .aggregate { _, acc: MutableSet<Int>?, e, _ ->
            acc?.apply { add(e.second) } ?: mutableSetOf(e.second)
        }

    // build top left 2x2 block
    val corner = neighbors.entries.first { it.value.size == 2 }.key
    val map = mutableListOf(mutableListOf(corner))
    map[0].add(neighbors[corner]!!.first())
    map.add(mutableListOf(neighbors[corner]!!.last(), -1))
    map[1][1] =
        neighbors.entries.first { n ->
            listOf(map[0][1], map[1][0]).all { n.key in neighbors[it]!! } &&
                n.key != corner
        }.key
    val usedKeys = map.flatten().toMutableSet()

    // build up square iteratively
    var size = 2
    while (size * size < input.size) {
        // added right side
        map[0].add(
            neighbors[map[0][size - 1]]!!
                .first { n -> n !in usedKeys }
                .also { usedKeys.add(it) },
        )
        for (i in 1..<size) {
            map[i].add(
                neighbors[map[i - 1][size]]!!
                    .first { n -> n in neighbors[map[i][size - 1]]!! && n !in usedKeys }
                    .also { usedKeys.add(it) },
            )
        }

        // added bottom side
        map.add(
            sequenceOf(
                neighbors[map[size - 1][0]]!!
                    .first { n -> n !in usedKeys }
                    .also { usedKeys.add(it) },
            ).plus(listOf(-1).repeat(size)).toMutableList(),
        )
        for (i in 1..size) {
            map[size][i] =
                neighbors[map[size][i - 1]]!!
                    .first { n -> n in neighbors[map[size - 1][i]]!! && n !in usedKeys }
                    .also { usedKeys.add(it) }
        }

        size++
    }

    return map
}

private fun part1(map: List<List<Int>>): Int = map[map.size / 2][map.size / 2]

private fun part2(map: List<List<Int>>): String {
    val light1 = 47 by 30
    val light2 = 29 by 59
    val light3 = 56 by 35

    val actual1 = map.findPos { it == 1 }
    val actual2 = map.findPos { it == 2 }
    val actual3 = map.findPos { it == 3 }

    val translation = light1 - actual1 // translation by 20,26; that has to be on purpose
//    println(actual2 + t)
//    println(actual3 + t)
    // i got freebies :) (just like probably everyone)

    val coord = map.findPos { it == 2026 } + translation
    return "${coord.x},${coord.y}"
}
