package com.github.ked4ma.competitive.atcoder.awc0221

import com.github.ked4ma.competitive.common.input.default.*
import com.github.ked4ma.competitive.common.list.long.bound.*
import com.github.ked4ma.competitive.common.models.tree.segment.lazy.long.*
import com.github.ked4ma.competitive.common.models.tree.segment.lazy.long.ruq.max.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val (N, D) = nextLongList().let { (N, D) -> N.toInt() to D }
    val W = nextLongList()
    val W2 = W.sorted().distinct()

    val segTree = LazySegmentTree.RUQ_RMQ(W2.size, e = 0L)
    for (w in W) {
        val l = W2.lowerBound(w - D)
        val r = W2.lowerBound(w + D + 1)
        val x = W2.lowerBound(w)
        val v = segTree.query(l, r)
        segTree.set(x, v + 1)
    }
    println(N - segTree.queryAll())
}
