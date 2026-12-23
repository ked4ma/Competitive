package com.github.ked4ma.competitive.atcoder.awc0228

import com.github.ked4ma.competitive.common.input.default.*

fun main() {
    val (N, M, K) = nextIntList()
    val X = nextLongList().sorted()
    var ans = 0L
    repeat(K) {
        ans += X[it]
    }
    ans += X[0] * (M - K)
    println(ans)
}
