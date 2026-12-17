package com.github.ked4ma.competitive.atcoder.awc0224

import com.github.ked4ma.competitive.common.input.default.*
import kotlin.math.max

fun main() {
    val (N, K) = nextIntList()
    val ST = buildList {
        repeat(N) {
            val (S, T) = nextIntList()
            add(S to 0)
            add(T to 1)
        }
    }.sortedBy { it.first }

    var i = 0
    var k = 0
    var state = false
    var l = -1
    var ans = 0
    while (i < 2 * N) {
        val t = ST[i].first
        while (i < 2 * N && ST[i].first == t) {
            if (ST[i].second == 0) {
                k++
            } else {
                k--
            }
            i++
        }
        if (k == K) {
            if (!state) {
                state = true
                l = t
            }
        } else {
            if (state) {
                state = false
                ans = max(ans, t - l)
            }
        }
    }
    println(ans)
}
