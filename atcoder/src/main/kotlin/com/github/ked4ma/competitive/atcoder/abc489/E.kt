package com.github.ked4ma.competitive.atcoder.abc489

import com.github.ked4ma.competitive.common.array.any.d1.*
import com.github.ked4ma.competitive.common.input.default.*
import com.github.ked4ma.competitive.common.models.tree.fenwick.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val (N, M) = nextIntList()
    val lsb = sizedArray(M) { mutableListOf<Int>() }
    val lsr = sizedArray(M) { mutableListOf<Int>() }
    repeat(N) {
        val (S, L) = nextIntList()
        val l = S - 1
        val r = (l + L) % M
        if (l < r) {
            lsb[r].add(l)
        } else {
            lsr[l].add(r)
        }
    }
    var ans = 0L
    run {
        val ft = FenwickTree(M)
        for (r in 0 until M) {
            for (l in lsr[r]) {
                ft.add(l, 1)
            }
            for (l in lsb[r]) {
                ans += ft.sum(l, M)
            }
        }
    }
    run {
        val ft = FenwickTree(M)
        for (r in 0 until M) {
            ft.add(r, lsr[r].size.toLong())
        }
        for (r in 0 until M) {
            for (l in lsr[r]) ans += ft.sum(0, l + 1)
        }
    }
    println(ans)
}
