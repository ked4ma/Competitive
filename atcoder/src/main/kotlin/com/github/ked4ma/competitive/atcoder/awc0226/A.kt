package com.github.ked4ma.competitive.atcoder.awc0226

import com.github.ked4ma.competitive.common.input.default.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val (N, X) = nextIntList()
    var ans = 0
    repeat(N) {
        val AB = nextIntList().toSet()
        for (x in AB) {
            if (x == X) ans++
        }
    }
    println(ans)
}
