package com.github.ked4ma.competitive.atcoder.abc489

import com.github.ked4ma.competitive.common.array.boolean.d1.*
import com.github.ked4ma.competitive.common.array.int.d1.*
import com.github.ked4ma.competitive.common.input.default.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val N = nextInt()
    val A = nextIntList().map { it - 1 }
    val vis = sizedBooleanArray(N)
    val checking = sizedIntArray(N, -1)
    var ans = 0
    fun dfs(u: Int, i: Int) {
        if (vis[u]) return
        if (checking[u] != -1) {
            ans += i - checking[u]
            return
        }
        checking[u] = i
        dfs(A[u], i + 1)
        vis[u] = true
    }
    for (u in 0 until N) {
        dfs(u, 0)
    }
    println(ans)
}
