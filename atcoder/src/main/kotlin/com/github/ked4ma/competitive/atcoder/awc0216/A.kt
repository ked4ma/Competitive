package com.github.ked4ma.competitive.atcoder.awc0216

import com.github.ked4ma.competitive.common.input.default.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val (N, X, Y) = nextIntList()
    var ans = 0
    repeat(N) {
        val (A, B) = nextIntList()
        if (A <= X && B <= Y) ans++
    }
    println(ans)
}
