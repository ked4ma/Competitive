package com.github.ked4ma.competitive.atcoder.awc0222

import com.github.ked4ma.competitive.common.input.default.*
import com.github.ked4ma.competitive.common.repeat.*

fun main() {
    val N = nextInt()
    val S = times(N) { nextCharArray() }
    var ans = N.toLong().let { it * (it - 1) * (it - 2) / 6 }
    for (i in 0 until N) {
        val n = S[i].count { it == '1' }.toLong()
        ans -= n * (n - 1) / 2
    }
    println(ans)
}
