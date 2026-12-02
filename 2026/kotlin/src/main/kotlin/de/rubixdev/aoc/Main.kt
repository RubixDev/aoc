package de.rubixdev.aoc

private val DAYS: Days =
    mapOf(
        ::day1 to 1,
        ::day2 to 2,
    )

fun main() = runDays(DAYS, 2026)
