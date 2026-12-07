package com.github.ked4ma.competitive.atcoder.awc0216

import com.github.ked4ma.competitive.common.debug.*
import com.github.ked4ma.competitive.common.input.default.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val (N, M) = nextIntList()
    val S = nextCharArray()
    var n = 0
    for (i in 0 until N) {
        n += (i + 1) * (S[i] - '0')
        n %= M
    }
    _debug_println(M)
    var ans = 0
    for (i in 0 until N) {
        val x = S[i] - '0'
        val a = (i + 1) * x
        for (j in 0 until 10) {
            if (j == x) continue
            var m = n - a + (i + 1) * j
            m %= M
            m += M
            m %= M
            if (m == 0) ans++
        }
    }
    println(ans)
}
