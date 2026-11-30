package com.github.ked4ma.competitive.atcoder.awc0211

import com.github.ked4ma.competitive.common.array.long.d2.*
import com.github.ked4ma.competitive.common.input.default.*
import com.github.ked4ma.competitive.common.math.mod.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    MOD = MOD998244353
    val (N, M) = nextIntList()
    val A = nextCharArray()
    val B = nextCharArray()
    val T = nextCharArray()

    val dp = sized2DLongArray(N + 1, M + 1)
    dp[0][0] = 1
    for (i in 0..N) {
        for (j in 0..M) {
            if (dp[i][j] == 0L) continue
            if (i < N) {
                if (A[i] == T[i + j]) {
                    dp[i + 1][j] += dp[i][j]
                    dp[i + 1][j] %= MOD
                }
            }
            if (j < M) {
                if (B[j] == T[i + j]) {
                    dp[i][j + 1] += dp[i][j]
                    dp[i][j + 1] %= MOD
                }
            }
        }
    }
    println(dp[N][M])
}
