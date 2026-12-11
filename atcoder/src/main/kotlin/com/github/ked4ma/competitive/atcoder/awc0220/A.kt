package com.github.ked4ma.competitive.atcoder.awc0220

import com.github.ked4ma.competitive.common.boolean.*
import com.github.ked4ma.competitive.common.input.default.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val N = nextInt()
    val S = nextCharArray()
    var h = 0
    for (c in S) {
        when (c) {
            'U' -> h++
            'D' -> h--
        }
    }
    println((h == 0).toYesNo())
}
