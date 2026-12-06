package de.rubixdev.aoc

private val DAYS: Days =
    mapOf(
        ::day1 to 1,
        ::day2 to 2,
        ::day3 to 3,
        ::day4 to 4,
        ::day5 to 5,
        ::day6 to 6,
    )

fun main() = runDays(DAYS, 2026)
