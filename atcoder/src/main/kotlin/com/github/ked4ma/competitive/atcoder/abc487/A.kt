package com.github.ked4ma.competitive.atcoder.abc487

import com.github.ked4ma.competitive.common.input.default.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val (A, B) = nextDoubleList()
    println(if (A * 2.54 > B) "A" else "B")
}
