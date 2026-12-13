package com.github.ked4ma.competitive.atcoder.abc488

import com.github.ked4ma.competitive.common.input.default.*
import com.github.ked4ma.competitive.common.list.long.cumlative.*
import com.github.ked4ma.competitive.common.list.long.dim.compress.cc.*
import com.github.ked4ma.competitive.common.models.tree.fenwick.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val (N, K) = nextLongList().let { (N, K) -> N.toInt() to K }
    val A = nextLongList()
    val S = A.cumulativeSum()
    fun judge(x: Long): Boolean {
        val comp = Compress()
        for (i in 0 until N + 1) {
            comp.add(S[i] - x * i)
        }
        val ft = FenwickTree(S.size + 1)
        var cnt = 0L
        for (i in 0 until N + 1) {
            val d = comp.get(S[i] - x * i)
            cnt += ft.sum(d + 1)
            ft.add(d, 1)
        }
        return cnt < K
    }

    var ok = 0L
    var ng = 1001001001L
    while (ok + 1 < ng) {
        val m = (ok + ng) / 2
        if (judge(m)) {
            ok = m
        } else {
            ng = m
        }
    }
    println(ok)
}
