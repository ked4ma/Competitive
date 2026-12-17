package com.github.ked4ma.competitive.atcoder.awc0224

import com.github.ked4ma.competitive.common.input.default.*
import com.github.ked4ma.competitive.common.repeat.*

fun main() {
    val (N, M) = nextIntList()
    val PX = times(N) {
        val (P, X) = nextIntList()
        P to X
    }.toMap()
    var a = N
    var b = 0
    var c = 0
    repeat(M) {
        val (Q, Y) = nextIntList()
        if (Q !in PX) {
            c++
        } else {
            a--
            if (PX.getValue(Q) != Y) b++
        }
    }
    println("$a $b $c")
}
