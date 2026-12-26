package com.github.ked4ma.competitive.atcoder.abc489

import com.github.ked4ma.competitive.common.input.default.*
import kotlin.math.max
import kotlin.math.min

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val (N, M) = nextIntList()
    val set = mutableSetOf<Pair<Int, Int>>()
    repeat(M) {
        val (a, b) = nextIntList()
        set.add(min(a, b) to max(a, b))
    }
    println(set.size)
}
