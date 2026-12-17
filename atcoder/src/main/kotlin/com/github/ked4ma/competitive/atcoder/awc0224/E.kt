package com.github.ked4ma.competitive.atcoder.awc0224

import com.github.ked4ma.competitive.common.array.int.d1.*
import com.github.ked4ma.competitive.common.array.long.d1.*
import com.github.ked4ma.competitive.common.debug.*
import com.github.ked4ma.competitive.common.input.default.*
import com.github.ked4ma.competitive.common.math.mod.*

fun main() {
    MOD = MOD998244353
    val (N, M) = nextIntList()
    val map = mutableMapOf<Int, String>()
    val arr = sizedIntArray(M + 1)
    repeat(N) {
        val s = next()
        val cnt = s.count { it == '1' }
        if (cnt !in map) {
            map[cnt] = s
            arr[cnt]++
        } else {
            if (map.getValue(cnt) != s) {
                println(0)
                return
            }
            arr[cnt]++
        }
    }
    run {
        map.entries.sortedBy { it.key }.windowed(2, 1).forEach { (a, b) ->
            for (i in 0 until M) {
                if (a.value[i] == '1' && b.value[i] == '0') {
                    println(0)
                    return
                }
            }
        }
    }

    val perm = sizedLongArray(2001, 1)
    run {
        var x = 1L
        for (i in 1 until 2001) {
            x *= i
            x %= MOD
            perm[i] = x
        }
    }

    var ans = 1L
    var preCnt = 0
    for (i in 0 until M + 1) {
        if (arr[i] > 0) {
            ans *= perm[i - preCnt]
            ans %= MOD
            ans *= perm[arr[i]]
            ans %= MOD
            preCnt = i
        }
        _debug_println("$i $ans")
    }
    ans *= perm[M - preCnt]
    ans %= MOD
    println(ans)
}
