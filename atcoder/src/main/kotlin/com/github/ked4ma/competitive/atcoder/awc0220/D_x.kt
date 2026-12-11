package com.github.ked4ma.competitive.atcoder.awc0220

import com.github.ked4ma.competitive.common.input.default.*
import com.github.ked4ma.competitive.common.math.long.mod.*
import com.github.ked4ma.competitive.common.math.mod.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    MOD = MOD10e9_7
    val (N, K) = nextLongList()
    val W = nextLongList()
    val S = W.sum()
    var ans = 0L
    for (w in W) {
        ans += 1L.minusMod(1L.minusMod(w.divMod(S)).powMod(K))
        ans %= MOD
    }
    println(ans)
}
