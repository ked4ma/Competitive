package com.github.ked4ma.competitive.atcoder.awc0216

import com.github.ked4ma.competitive.common.array.any.d1.*
import com.github.ked4ma.competitive.common.array.int.d1.*
import com.github.ked4ma.competitive.common.array.long.d1.*
import com.github.ked4ma.competitive.common.debug.*
import com.github.ked4ma.competitive.common.input.default.*
import com.github.ked4ma.competitive.common.repeat.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val N = nextInt()
    val WC = times(N) {
        val (W, C) = nextLongList()
        W to C
    }
    val G = sizedArray(N) { mutableListOf<Int>() }
    repeat(N - 1) {
        val (u, v) = nextIntList().map { it - 1 }
        G[u].add(v)
        G[v].add(u)
    }

    val wArr = sizedLongArray(N, 0)
    val cArr = sizedIntArray(N, 0)
    run {
        fun dfs(u: Int = 0, p: Int = -1) {
            var (w, C) = WC[u]
            var c = 0
            for (v in G[u]) {
                if (v == p) continue
                dfs(v, u)
                w += wArr[v]
                c += cArr[v]
            }
            wArr[u] = w
            if (w <= C) c++
            cArr[u] = c
        }
        dfs()
    }
    _debug_println(wArr)
    _debug_println(cArr)

    var ans = 0
    fun dfs(u: Int = 0, p: Int = -1) {
        var (w, C) = WC[u]
        var c = 0
        for (v in G[u]) {
            w += wArr[v]
            c += cArr[v]
        }
        run {
            val d = if (w <= C) c + 1 else c
            _debug_println("$u($C): $w $c, $d")
            if (d == N) ans++
        }
        for (v in G[u]) {
            if (v == p) continue
            val w2 = w - wArr[v]
            val c2 = c - cArr[v]
            val d = if (w2 <= C) c2 + 1 else c2
            _debug_println("w2, c2 : $w2, $c2 $d")
            wArr[u] = w2
            cArr[u] = d
            dfs(v, u)
        }
    }
    dfs()
    println(ans)
}
