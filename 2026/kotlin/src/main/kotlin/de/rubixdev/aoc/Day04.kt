package de.rubixdev.aoc

fun day4(input: String): Day = sequence {
    val example = """
        rro??
        ?g
        ?g???
        ??r?????
        ??g?
        ??
        yy?v?o
        ???v
        b?g??
        ?y??v?or
        ????r?o
        ??
        ?????
        ?r??v?r
    """.trimIndent()
//    val input = example.lines()
    val input = input.lines()
        .map { line -> line.map { if (it == '?') null else it } }

    yield(null)
    yield(part1(input))
    yield(part2(input))
}

private fun scanBarcode(barcode: List<Char?>): Int = (1..barcode.size).asSequence()
    .map { n -> barcode.take(n) }
    .first { pattern ->
        val pat = pattern.toMutableList()
        !barcode.asSequence().filterIndexed { i, c ->
            val patIdx = i % pat.size
            if (c != null && pat[patIdx] == null) pat[patIdx] = c
            c != null && pat[patIdx] != c
        }.any()
    }.size

private fun part1(input: List<List<Char?>>): Int = input
    .sumOf(::scanBarcode)

private fun part2(input: List<List<Char?>>): Int = input
    .flatten()
    .let(::scanBarcode)
