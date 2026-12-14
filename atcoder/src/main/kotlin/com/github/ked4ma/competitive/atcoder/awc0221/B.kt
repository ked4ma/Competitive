package com.github.ked4ma.competitive.atcoder.awc0221

import com.github.ked4ma.competitive.common.input.default.*
import com.github.ked4ma.competitive.common.repeat.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val (N, P) = nextIntList()
    val AB = times(N) {
        val (A, B) = nextIntList()
        A to B
    }
    var ans = 0
    for (i in 0 until N) {
        val (a1, b1) = AB[i]
        for (j in i + 1 until N) {
            val (a2, b2) = AB[j]
            if ((b1 + b2) * 100 >= P * (a1 + a2)) ans++
        }
    }
    println(ans)
}
