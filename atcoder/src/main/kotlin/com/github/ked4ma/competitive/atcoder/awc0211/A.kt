package com.github.ked4ma.competitive.atcoder.awc0211

import com.github.ked4ma.competitive.common.input.default.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val (A, B, C) = nextLongList()
    println(C - A * B)
}
