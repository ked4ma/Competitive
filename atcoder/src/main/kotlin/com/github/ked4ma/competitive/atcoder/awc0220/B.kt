package com.github.ked4ma.competitive.atcoder.awc0220

import com.github.ked4ma.competitive.common.array.int.d1.*
import com.github.ked4ma.competitive.common.input.default.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val (N, M) = nextIntList()
    val arr = sizedIntArray(N)
    repeat(M) {
        val (S, T) = nextList()
        for (j in 0 until N) {
            when {
                S[j] == '1' && T[j] == '1' -> {
                    if (arr[j] == 2) {
                        println(0)
                        return
                    }
                    arr[j] = 1
                }

                S[j] == '0' && T[j] == '1' -> {
                    println(0)
                    return
                }

                S[j] == '1' && T[j] == '0' -> {
                    if (arr[j] == 1) {
                        println(0)
                        return
                    }
                    arr[j] = 2
                }
            }
        }
    }
    var ans = 1
    for (j in 0 until N) {
        if (arr[j] == 0) ans *= 2
    }
    println(ans)
}
