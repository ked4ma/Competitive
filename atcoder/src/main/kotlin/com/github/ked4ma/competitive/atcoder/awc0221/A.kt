package com.github.ked4ma.competitive.atcoder.awc0221

import com.github.ked4ma.competitive.common.input.default.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val N = nextInt()
    val A = nextIntList()
    val ans = StringBuilder()
    for (a in A) {
        ans.append('a' + (a - 1))
    }
    println(ans)
}
