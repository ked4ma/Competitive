package com.github.ked4ma.competitive.atcoder.abc490

import com.github.ked4ma.competitive.common.input.default.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val (N, K) = nextIntList()
    val A = nextLongList()

    data class D(val d: Int, var c: Long)

    val q = ArrayDeque<D>()
    var open = 0L
    var ans = 0L
    repeat(N) { i ->
        while (open > A[i]) {
            val data = q.first()
            if (open - data.c < A[i]) {
                val x = open - A[i]
                open -= x
                data.c -= x
                break
            }
            open -= data.c
            q.removeFirst()
        }
        while (open > 0 && q.first().d <= i) {
            open -= q.first().c
            q.removeFirst()
        }

        val rem = A[i] - open
        if (rem > 0) {
            ans += rem
            q.add(D(i + K, rem))
            open += rem
        }
    }
    println(ans)
}
