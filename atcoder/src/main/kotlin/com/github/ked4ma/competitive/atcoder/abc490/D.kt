package com.github.ked4ma.competitive.atcoder.abc490

import com.github.ked4ma.competitive.common.array.any.d1.*
import com.github.ked4ma.competitive.common.array.int.d1.*
import com.github.ked4ma.competitive.common.input.default.*
import com.github.ked4ma.competitive.common.number.inf.*
import com.github.ked4ma.competitive.common.number.int.bit.*
import kotlin.math.min

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val (N, M, Y) = nextIntList().let { (N, M, Y) -> Triple(N, M, Y.toLong()) }
    data class D(val u: Int, val c: Int)

    val P = nextLongList()

    val G = sizedArray(N) { mutableListOf<D>() }
    repeat(M) {
        val (u, v, c) = nextIntList().map { it - 1 }
        G[u].add(D(v, c))
        G[v].add(D(u, c))
    }

    var ans = INT_INF
    for (t in 1 until (1 shl 8)) {
        var ticket = 0L
        for (j in 0 until 8) {
            if (t.bit(j)) ticket += P[j]
        }
        if (ticket > Y) continue
        val cost = sizedIntArray(N, INT_INF)
        cost[0] = 0
        val q = ArrayDeque<D>()
        q.add(D(0, 0))
        while (q.isNotEmpty()) {
            val (u, s) = q.removeFirst()
            for ((v, c) in G[u]) {
                if (cost[v] != INT_INF) continue
                if (!t.bit(c)) continue
                cost[v] = s + 1
                q.add(D(v, s + 1))
            }
        }
        ans = min(ans, cost[N - 1])
    }

    if (ans == INT_INF) ans = -1
    println(ans)
}
