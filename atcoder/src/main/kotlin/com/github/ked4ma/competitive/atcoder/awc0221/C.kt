package com.github.ked4ma.competitive.atcoder.awc0221

import com.github.ked4ma.competitive.common.array.boolean.d1.*
import com.github.ked4ma.competitive.common.input.default.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val (N, Q) = nextIntList()
    val read = sizedBooleanArray(N)
    var i = 0
    repeat(Q) {
        val t = nextInt() - 1
        read[t] = true
        while (i < N && read[i]) i++
        println(i)
    }
}
