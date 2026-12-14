package com.github.ked4ma.competitive.atcoder.awc0221

import com.github.ked4ma.competitive.common.debug.*
import com.github.ked4ma.competitive.common.input.default.*
import com.github.ked4ma.competitive.common.math.long.pow.*
import com.github.ked4ma.competitive.common.math.prime.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val N = nextInt()
    val A = nextLongList().sortedDescending()
    _debug_println(A)
    val P = primes(1_000)
    val map = mutableMapOf<Long, ArrayDeque<Long>>()
    var ans = 0L
    for (a in A) {
        var n = a
        var b = 1L
        var c = 1L
        for (p in P) {
            var cnt = 0
            while (n % p == 0L) {
                cnt++
                n /= p
            }
            b *= p.pow(cnt % 3)
            c *= p.pow((3 - cnt % 3) % 3)
        }
        if (n > 1) {
            b *= n
            c *= n * n
        }
        if (c in map && map.getValue(c).isNotEmpty()) {
            ans += a * map.getValue(c).removeFirst()
        } else {
            map.putIfAbsent(b, ArrayDeque())
            map.getValue(b).add(a)
        }
    }
    println(ans)
}
