package com.github.ked4ma.competitive.atcoder.abc487

import com.github.ked4ma.competitive.common.array.any.d2.*
import com.github.ked4ma.competitive.common.array.int.d2.*
import com.github.ked4ma.competitive.common.input.default.*
import com.github.ked4ma.competitive.common.number.inf.*
import com.github.ked4ma.competitive.common.repeat.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val N = nextInt()
    val A = times(N) {
        nextIntList()
    }
    val dirs = listOf(
        1 to 0,
        -1 to 0,
        0 to 1,
        0 to -1,
    )
    val G = sized2DArray(N, N) { mutableListOf<Pair<Int, Int>>() }
    for (i in 0 until N) {
        for (j in 0 until N) {
            for ((di, dj) in dirs) {
                val ni = i + di
                val nj = j + dj
                if (ni !in 0 until N || nj !in 0 until N) continue
                if ((i + j) % 2 == 0) {
                    if (A[i][j] <= A[ni][nj]) continue
                } else {
                    if (A[i][j] >= A[ni][nj]) continue
                }
                G[i][j] += ni to nj
            }
        }
    }
    val arr = sized2DIntArray(N, N, INT_INF)

    data class D(val i: Int, val j: Int, val c: Int)

    val q = ArrayDeque<D>()
    q.add(D(0, 0, 1))
    while (q.isNotEmpty()) {
        val (i, j, c) = q.removeFirst()
        if (arr[i][j] != INT_INF) continue
        arr[i][j] = c
        for ((ni, nj) in G[i][j]) {
            if (arr[ni][nj] != INT_INF) continue
            q.add(D(ni, nj, c + 1))
        }
    }
    var ans = arr[N - 1][N - 1]
    if (ans == INT_INF) ans = -1
    println(ans)
}
