package com.github.ked4ma.competitive.atcoder.awc0228

import com.github.ked4ma.competitive.common.array.any.d1.*
import com.github.ked4ma.competitive.common.array.boolean.d1.*
import com.github.ked4ma.competitive.common.debug.*
import com.github.ked4ma.competitive.common.input.default.*
import kotlin.math.max

fun main() {
    // eulerian trail
    val (N, M) = nextIntList()
    val G = sizedArray(N) { mutableListOf<Int>() }
    repeat(M) {
        val (u, v) = nextIntList().map { it - 1 }
        G[u].add(v)
        G[v].add(u)
    }

    val vis = sizedBooleanArray(N)
    fun dfs(u: Int): Int {
        if (vis[u]) return 0
        vis[u] = true
        var cnt = G[u].size % 2
        for (v in G[u]) {
            if (dfs(v) % 2 == 1) cnt++
        }
        return cnt
    }

    var d = 0
    for (u in 0 until N) {
        if (vis[u] || G[u].isEmpty()) continue
        d += max(1, dfs(u) / 2)
    }
    _debug_println(d)
    println(d)
}
