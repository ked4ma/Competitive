package com.github.ked4ma.competitive.atcoder.awc0222

import com.github.ked4ma.competitive.common.array.boolean.d2.*
import com.github.ked4ma.competitive.common.array.long.d2.*
import com.github.ked4ma.competitive.common.input.default.*
import com.github.ked4ma.competitive.common.repeat.*
import kotlin.math.max
import kotlin.math.min

fun main() {
    val (H, W, T) = nextIntList()
    var t = 0L
    val A = times(H) { nextLongList().toLongArray() }.toTypedArray()
    for (h in 0 until H) {
        for (w in 0 until W) {
            t += A[h][w]
        }
    }
    val dirs = listOf(
        0 to 1,
        1 to 0,
        0 to -1,
        -1 to 0,
    )
    val sea = sized2DBooleanArray(H, W)
    fun dfs(h: Int, w: Int) {
        sea[h][w] = true
        for ((dh, dw) in dirs) {
            val nh = h + dh
            val nw = w + dw
            if (nh !in 0 until H || nw !in 0 until W || A[nh][nw] > 0 || sea[nh][nw]) continue
            dfs(nh, nw)
        }
    }
    run {
        for (h in 0 until H) {
            for (w in 0 until W) {
                if (A[h][w] == 0L) dfs(h, w)
            }
        }
    }
    repeat(T) {
        val arr = sized2DLongArray(H, W)
        for (h in 0 until H) {
            for (w in 0 until W) {
                if (sea[h][w]) continue
                for ((dh, dw) in dirs) {
                    val nh = h + dh
                    val nw = w + dw
                    if (nh !in 0 until H || nw !in 0 until W || sea[nh][nw]) arr[h][w]++
                }
            }
        }
        for (h in 0 until H) {
            for (w in 0 until W) {
                if (arr[h][w] == 0L) continue
                t -= min(A[h][w], arr[h][w])
                A[h][w] = max(0, A[h][w] - arr[h][w])
                if (A[h][w] == 0L) dfs(h, w)
            }
        }
    }
    println(t)
}
