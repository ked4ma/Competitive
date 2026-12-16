package com.github.ked4ma.competitive.atcoder.awc0223

import com.github.ked4ma.competitive.common.input.default.*
import com.github.ked4ma.competitive.common.math.div.ceil.*
import com.github.ked4ma.competitive.common.repeat.*

fun main() {
    val (N, K, X) = nextLongList().let { (N, K, X) -> Triple(N.toInt(), K, X) }
    val AB = times(N) {
        val (A, B) = nextLongList()
        A to B
    }.sortedBy { (a, b) -> b - a }
    var k = K
    var cnt = 0
    for ((a, b) in AB) {
        if (a >= b) {
            cnt++
            continue
        }
        val x = (b - a).ceilDiv(X)
        if (k < x) break
        cnt++
        k -= x
    }
    println(N - cnt)
}
