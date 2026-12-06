package com.github.ked4ma.competitive.atcoder.abc487

import com.github.ked4ma.competitive.common.debug._debug_println
import com.github.ked4ma.competitive.common.input.default.*
import com.github.ked4ma.competitive.common.math.gcd.long.*
import com.github.ked4ma.competitive.common.math.lcm.*
import com.github.ked4ma.competitive.common.math.long.mod.*
import com.github.ked4ma.competitive.common.math.mod.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    MOD = MOD998244353
    fun len(): Long {
        val (A, B, K) = nextLongList()

        var ra = 9L % A
        var rb = 9L % B
        var k = K
        repeat(20) { i ->
            if (ra == 0L && rb != 0L) {
                k--
                if (k == 0L) return i.toLong()
            }
            ra = (ra * 10 + 9) % A
            rb = (rb * 10 + 9) % B
        }

        fun f(r: Long, m: Long): Pair<Long, Long> {
            var sr = r
            var c = 0L
            var x = -1L
            while (true) {
                if (sr == 0L) x = c
                sr = (sr * 10 + 9) % m
                c++
                if (sr == r) break
            }
            return c to x
        }

        val (ca, xa) = f(ra, A)
        val (cb, xb) = f(rb, B)
        _debug_println("$A:\t$ra $ca $xa")
        _debug_println("$B:\t$rb $cb $xb")

        if (xa == -1L) return -1
        val g = gcd(ca, cb)
        if (xb == -1L || xa % g != xb % g) {
            return 20 + (k - 1) * ca + xa
        }
        val l = lcm(ca, cb)
        val num = l / ca - 1
        if (num == 0L) return -1
        val t = (k - 1) / num
        val ans = 20 + t * l
        k -= num * t
        run {
            var i = xa
            while (true) {
                if (i % cb != xb) {
                    k--
                    if (k == 0L) return ans + i
                }
                i += ca
            }
        }
    }

    val w = len()
    _debug_println(w)
    if (w == -1L) {
        println(-1)
        return
    }
    println(10L.powMod(w + 1).minusMod(1))
}
