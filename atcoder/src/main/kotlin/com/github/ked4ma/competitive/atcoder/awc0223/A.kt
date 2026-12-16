package com.github.ked4ma.competitive.atcoder.awc0223

import com.github.ked4ma.competitive.common.input.default.*

fun main() {
    val N = nextIntList()
    val A = nextIntList()
    val ans = StringBuilder()
    for (a in A) {
        ans.append(
            when {
                a >= 70 -> "H"
                a >= 30 -> "M"
                else -> "S"
            }
        )
    }
    println(ans)
}
