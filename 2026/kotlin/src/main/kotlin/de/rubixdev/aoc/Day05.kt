package de.rubixdev.aoc

fun day5(input: String): Day = sequence {
    val example = "[9] [*9] [/2] [1->9] [oct] [bksp]"
//    val input = example.split(' ')
    val input = input.split(' ')
        .asSequence()
        .map { btn -> btn.trim('[', ']') }
        .map { btn ->
            when {
                btn.startsWith('*') -> Mul(btn.drop(1).toInt())
                btn.startsWith('/') -> Div(btn.drop(1).toInt())
                btn == "oct" -> Oct
                btn == "bksp" -> Bksp
                btn.length > 1 -> Rep(btn.first().digitToInt(), btn.last().digitToInt())
                else -> Num(btn.toInt())
            }
        }
        .toList()

    yield(null)
    yield(part1(input))
    yield(part2(input))
}

sealed class Button
data class Num(val a: Int) : Button()
data class Mul(val a: Int) : Button()
data class Div(val a: Int) : Button()
data class Rep(val a: Int, val b: Int) : Button()
data object Oct : Button()
data object Bksp : Button()

private fun bfs(buttons: List<Button>, shouldEnd: (n: Int, disp: String) -> Boolean): Long {
    val nums = mutableSetOf(0L)
    val queue = ArrayDeque(buttons.map { Triple("0", 0, it) })
    while (queue.isNotEmpty()) {
        val (disp, n, btn) = queue.removeFirst()
        val newDisp = when (btn) {
            is Num -> disp.trimStart('0') + btn.a.digitToChar()
            is Mul -> (disp.toLong() * btn.a).toString()
            is Div -> (disp.toLong() / btn.a).toString()
            is Rep -> disp.replace(btn.a.digitToChar(), btn.b.digitToChar())
            is Oct -> disp.toLong().toString(8)
            is Bksp -> disp.dropLast(1).ifEmpty { "0" }
        }
        if (shouldEnd(n, newDisp) || !nums.add(newDisp.toLong())) continue

        queue.addAll(buttons.map { Triple(newDisp, n + 1, it) })
    }
    return nums.sum()
}

private fun part1(input: List<Button>): Long = bfs(input) { n, _ -> n >= 3 }
private fun part2(input: List<Button>): Long = bfs(input) { _, disp -> disp.length > 4 }
