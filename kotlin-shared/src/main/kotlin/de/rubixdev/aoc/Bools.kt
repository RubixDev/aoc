package de.rubixdev.aoc

fun <T> Boolean.then(f: () -> T): T? = when (this) {
    true -> f()
    false -> null
}

fun Boolean.thenAlso(f: () -> Unit): Boolean = when (this) {
    true -> also { f() }
    false -> false
}
