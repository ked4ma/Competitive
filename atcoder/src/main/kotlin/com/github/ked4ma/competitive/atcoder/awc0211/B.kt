package com.github.ked4ma.competitive.atcoder.awc0211

import com.github.ked4ma.competitive.common.input.default.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val N = nextInt()
    val A = nextLongList()
    var d = 0L
    for (i in 0 until N - 1) {
        if (A[i] >= A[i + 1]) d += 86400
    }
    println(d + A.last() - A.first())
}
