package com.github.ked4ma.competitive.atcoder.abc488

import com.github.ked4ma.competitive.common.array.int.d1.*
import com.github.ked4ma.competitive.common.debug.*
import com.github.ked4ma.competitive.common.input.default.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val N = nextInt()
    val P = nextIntList().map { it - 1 }

    var arr = sizedIntArray(N)
    for (i in 0 until N) {
        arr[i] = P[i]
    }
    for (k in 0 until 30) {
        var pre = sizedIntArray(N)
        arr = pre.also { pre = arr }
        for (i in 0 until N) {
            arr[i] = pre[pre[i]]
        }
    }
    _debug_println(arr)
    val cnt = sizedIntArray(N)
    var ans = 0L
    for (i in 0 until N) {
        ans += cnt[arr[i]]
        cnt[arr[i]]++
    }
    println(ans)
}
