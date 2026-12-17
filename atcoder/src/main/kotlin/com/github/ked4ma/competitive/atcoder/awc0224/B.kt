package com.github.ked4ma.competitive.atcoder.awc0224

import com.github.ked4ma.competitive.common.array.boolean.d1.*
import com.github.ked4ma.competitive.common.array.boolean.d2.*
import com.github.ked4ma.competitive.common.input.default.*

fun main() {
    val (N, M, Q) = nextIntList()
    val arr = sized2DBooleanArray(N, M)
    val arr2 = sizedBooleanArray(N)
    repeat(Q) {
        val (t, x) = nextIntList()
        when (t) {
            1 -> {
                arr2[x - 1] = !arr2[x - 1]
            }

            2 -> {
                for (i in 0 until N) {
                    if (arr2[i]) {
                        arr[i][M - x] = true
                    } else {
                        arr[i][x - 1] = true
                    }
                }
            }
        }
    }
    println(arr.joinToString(" ") {
        it.count { it }.toString()
    })
}
