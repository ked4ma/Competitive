package com.github.ked4ma.competitive.atcoder.awc0223

import com.github.ked4ma.competitive.common.input.default.*

fun main() {
    val (N, L, U) = nextIntList()
    val T = nextIntList()
    var s = false
    var ans = 0
    for (t in T) {
        when {
            t <= L -> {
                if (!s) ans++
                s = true
            }

            t >= U -> {
                s = false
            }
        }
    }
    println(ans)
}
