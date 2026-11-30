package com.github.ked4ma.competitive.atcoder.awc0211

import com.github.ked4ma.competitive.common.array.any.d1.*
import com.github.ked4ma.competitive.common.array.int.d1.*
import com.github.ked4ma.competitive.common.array.int.output.*
import com.github.ked4ma.competitive.common.input.default.*
import java.util.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val (N, M) = nextIntList()
    val W = nextIntList()
    val S = nextIntList()

    data class D(val i: Int, val w: Int)

    val arr = sizedArray(M + 1) { mutableListOf<D>() }
    for (i in 0 until N) {
        arr[S[i] - 1].add(D(i, W[i]))
    }
    val carry = PriorityQueue<D>(compareByDescending { it.w })
    val ans = sizedIntArray(M)
    for (i in 0 until M) {
        carry.addAll(arr[i])
        if (carry.isEmpty()) continue
        ans[i] = carry.poll().i + 1
    }
    ans.println("\n")
}
