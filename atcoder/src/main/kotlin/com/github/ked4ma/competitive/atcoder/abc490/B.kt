package com.github.ked4ma.competitive.atcoder.abc490

import com.github.ked4ma.competitive.common.input.default.*
import kotlin.math.max

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val N = nextInt()
    val A = nextIntList()
    val B = nextIntList()

    var ans = 0
    for (i in 0 until N) {
        var cnt = 0
        for (j in 0 until N) {
            if (A[(i + j) % N] == B[j]) cnt++
        }
        ans = max(ans, cnt)
    }
    println(ans)
}
