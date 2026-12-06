package de.rubixdev.aoc

fun <T> Boolean.then(f: () -> T): T? = when (this) {
    true -> f()
    false -> null
}

fun Boolean.thenAlso(f: () -> Unit): Boolean = when (this) {
    true -> also { f() }
    false -> false
}

fun <T> T.require(predicate: (T) -> Boolean): T? = when (predicate(this)) {
    true -> this
    false -> null
}
