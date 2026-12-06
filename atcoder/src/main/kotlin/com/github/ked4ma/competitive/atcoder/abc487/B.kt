package com.github.ked4ma.competitive.atcoder.abc487

import com.github.ked4ma.competitive.common.input.default.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val (A, B) = nextIntList()
    if (A * 2 - 1 < B) {
        println(-1)
        return
    }

//    val n = log2((2.0 * A) / (2.0 * A - B))
//    var m = n.toInt()
//    if (n > m) m++
//    println(m)
    var a = A.toDouble()
    var n = 0.0
    var i = 0
    while (n < B) {
        n += a
        a /= 2
        i++
    }
    println(i)
}
