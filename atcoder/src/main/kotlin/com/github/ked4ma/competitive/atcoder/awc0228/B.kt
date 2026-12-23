package com.github.ked4ma.competitive.atcoder.awc0228

import com.github.ked4ma.competitive.common.input.default.*

fun main() {
    val (N, W) = nextIntList()
    val S = next().let { it + it }
    val T = next()
    var ans = 0
    for (i in 0 until N) {
        var cnt = 0
        for (j in 0 until W) {
            if (T[j] == '?' || S[i + j] == T[j]) cnt++
        }
        if (cnt == W) ans++
    }
    println(ans)
}
