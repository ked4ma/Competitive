package com.github.ked4ma.competitive.atcoder.abc487

import com.github.ked4ma.competitive.common.debug.*
import com.github.ked4ma.competitive.common.input.default.*
import com.github.ked4ma.competitive.common.number.inf.*
import com.github.ked4ma.competitive.common.repeat.*
import kotlin.math.max
import kotlin.math.min

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val (N, M) = nextIntList()

    val S = times(N) {
        val (sr, sc) = nextIntList().map { it - 1 }
        sr to sc
    }.toSet()
    val T = times(M) {
        val (tr, tc) = nextIntList().map { it - 1 }
        tr to tc
    }.toSet()
    if (S.size > T.size) {
        println(-1)
        return
    }
    fun size(list: Set<Pair<Int, Int>>): List<Int> {
        var (t, b, l, r) = listOf(INT_INF, -1, INT_INF, -1)
        for ((tr, tc) in list) {
            t = min(t, tr)
            b = max(b, tr)
            l = min(l, tc)
            r = max(r, tc)
        }
        _debug_println("$t $b $l $r")
        return listOf(t, b, l, r)
    }

    fun judge(l: Pair<Int, Int>, r: Pair<Int, Int>): Boolean {
        val set = mutableSetOf<Pair<Int, Int>>()
        for ((sr, sc) in S) {
            val key1 = sr + l.first to sc + l.second
            if (key1 in T) {
                set += key1
            } else {
                return false
            }
            val key2 = sr + r.first to sc + r.second
            if (key2 in T) {
                set += key2
            } else {
                return false
            }
        }

        return set.size == T.size
    }

    val sSize = size(S)
    val tSize = size(T)
    val L = listOf(
        // tl
        tSize[0] - sSize[0] to tSize[2] - sSize[2],
        // bl
        tSize[1] - sSize[1] to tSize[2] - sSize[2],
    )
    val R = listOf(
        // tr
        tSize[0] - sSize[0] to tSize[3] - sSize[3],
        // br
        tSize[1] - sSize[1] to tSize[3] - sSize[3],
    )
    for (l in L) {
        for (r in R) {
            if (judge(l, r)) {
                println(2)
                println("${l.first} ${l.second}")
                println("${r.first} ${r.second}")
                return
            }
        }
    }
    println(-1)
}
