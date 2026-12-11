package com.github.ked4ma.competitive.atcoder.awc0220

import com.github.ked4ma.competitive.common.input.default.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val (N, P) = nextIntList()
    val A = nextIntList().sorted()
    var k = 0
    for (i in 0 until N) {
        if (P + k >= A[i]) {
            k++
        } else {
            break
        }
    }
    println(k)
}
