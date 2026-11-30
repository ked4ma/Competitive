package com.github.ked4ma.competitive.atcoder.awc0211

import com.github.ked4ma.competitive.common.array.int.d1.*
import com.github.ked4ma.competitive.common.input.default.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val (N, M, K) = nextIntList()
    val W = nextLongList()
    val cnt = sizedIntArray(N)
    repeat(M - 1) {
        val V = nextIntList()
        for (j in 0 until N) {
            cnt[j] += V[j]
        }
    }

    var k = K
    var ans = 0L
    W.withIndex().sortedByDescending { it.value }.forEach { (i, w) ->
        if (cnt[i] > M / 2) {
            if (k > 0) {
                k--
                ans += w
            }
        } else {
            ans += w
        }
    }
    println(ans)
}
