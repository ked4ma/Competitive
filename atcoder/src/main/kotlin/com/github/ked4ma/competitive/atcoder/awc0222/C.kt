package com.github.ked4ma.competitive.atcoder.awc0222

import com.github.ked4ma.competitive.common.debug._debug_print
import com.github.ked4ma.competitive.common.debug._debug_println
import com.github.ked4ma.competitive.common.input.default.*

fun main() {
    val (N, K) = nextIntList()
    val A = nextIntList()

    val cnt = mutableMapOf<Int, Long>().withDefault { 0 }
    var ans = 0L
    for (a in A) {
        ans += cnt.getValue((K - a % K) % K)
        cnt[a % K] = cnt.getValue(a % K) + 1
    }
    _debug_println(cnt)
    println(ans)
}
