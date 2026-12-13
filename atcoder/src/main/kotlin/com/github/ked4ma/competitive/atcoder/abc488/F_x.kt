package com.github.ked4ma.competitive.atcoder.abc488

import com.github.ked4ma.competitive.common.array.any.d1.*
import com.github.ked4ma.competitive.common.array.int.d1.*
import com.github.ked4ma.competitive.common.input.default.*
import com.github.ked4ma.competitive.common.math.mod.*
import com.github.ked4ma.competitive.common.models.number.mod.long.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    MOD = MOD998244353
    val m = nextInt()
    val n = 2 * m
    val set = mutableSetOf<Pair<Int, Int>>()
    val deg = sizedIntArray(n)
    val self = sizedIntArray(n)
    repeat(m) {
        var (A, B) = nextIntList().map { it - 1 }
        if (A > B) A = B.also { B = A }
        if (A == B) {
            self[A]++
        } else {
            set += A to B
        }
        deg[A]++
        deg[B]++
    }

    val i2 = 2.toModLong().inv()
    val p2 = sizedArray(n + 1, 1.toModLong())
    for (i in 0 until n) p2[i + 1] = p2[i] * i2

    var sum = 0.toModLong()
    val p = sizedArray(n, 0.toModLong())
    for (i in 0 until n) {
        if (self[i] > 0) {
            p[i] = 1.toModLong()
        } else {
            p[i] += 1.toModLong() - p2[deg[i]]
        }
        sum += p[i]
    }
    var ans = sum * sum
    for (i in 0 until n) {
        ans -= p[i] * p[i]
        ans += p[i]
    }

    for ((a, b) in set) {
        if (a == b) continue
        ans -= p[a] * p[b] * 2
        var now = 1.toModLong()
        now -= 1.toModLong() - p[a]
        now -= 1.toModLong() - p[b]
        ans += now * 2
    }
    println(ans.toLong())
}
