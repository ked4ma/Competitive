package com.github.ked4ma.competitive.atcoder.abc488

import com.github.ked4ma.competitive.common.input.default.*
import com.github.ked4ma.competitive.common.number.inf.*
import kotlin.math.min

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val N = nextInt()
    val S = nextCharArray()
    val k = S.count { it == '1' }
    var one = 0
    var ans = INT_INF
    for (i in 0 until k - 1) {
        if (S[i] == '1') one++
    }
    for (i in k - 1 until N) {
        if (S[i] == '1') one++
        ans = min(ans, k - one)
        if (S[i - (k - 1)] == '1') one--
    }
    println(ans)
}
