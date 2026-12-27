package com.github.ked4ma.competitive.atcoder.abc490

import com.github.ked4ma.competitive.common.array.int.d1.*
import com.github.ked4ma.competitive.common.array.int.d1.chmax.*
import com.github.ked4ma.competitive.common.debug._debug_println
import com.github.ked4ma.competitive.common.input.default.*
import com.github.ked4ma.competitive.common.repeat.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val W = nextInt()
    val S = times(2) { nextCharArray() }
    var dp = sizedIntArray(2)
    if (S[0][0] == '.') dp[0] = 1
    if (S[1][0] == '.') dp[1] = 1
    for (i in 1 until W) {
        var pre = sizedIntArray(2)
        dp = pre.also { pre = dp }
        if (S[0][i] == '#') {
            dp.chmax(0, pre.max())
        } else {
            if (S[0][i - 1] == '.') {
                dp.chmax(0, pre[1] + 1)
            } else {
                dp.chmax(0, pre.max() + 1)
            }
        }
        if (S[1][i] == '#') {
            dp.chmax(1, pre.max())
        } else {
            if (S[1][i - 1] == '.') {
                dp.chmax(1, pre[0] + 1)
            } else {
                dp.chmax(1, pre.max() + 1)
            }
        }
        _debug_println("$i, ${dp.joinToString(" ")}")
    }
    println(dp.max())
}
