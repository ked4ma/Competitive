package com.github.ked4ma.competitive.atcoder.awc0226

import com.github.ked4ma.competitive.common.input.default.*
import com.github.ked4ma.competitive.common.list.int.bound.*
import kotlin.math.max
import kotlin.math.min

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val (N, K) = nextIntList()
    val S = nextCharArray()
    val r: Int
    val list = buildList {
        for (i in 0 until N) {
            if (S[i] == '#') add(i)
        }
        r = if (isNotEmpty()) last() - (K - 1) else 0
        add(N + 2 * K)
    }
    var ans = 0L
    for (i in 0 until N) {
        val p = list.lowerBound(i + K)
        // [max(i + K, r), min(N - K, list[p])]
        ans += max(0, min(N - K, list[p]) - max(i + K, r) + 1)
        if (S[i] == '#') break
    }
    println(ans)
}
//fun main() {
//    val (N, K) = nextIntList()
//    val S = nextCharArray()
//    if (N < 2 * K) {
//        println(0)
//        return
//    }
//    var l = K
//    while (l + K - 1 < N - 1 && S[l] == '.') l++
//    var r = N - 1 - (K - 1)
//    while (r > K && S[r + (K - 1)] == '.') r--
//    _debug_println("$l $r")
//
//    var ans = 0L
//    for (i in 0 until N - (2 * K - 1)) {
//        r = max(r, i + K)
//        l = max(l, i + K)
//        while (l + K - 1 < N - 1 && S[l] == '.') l++
//        if (l >= r) {
//            ans += l - r + 1
//            _debug_println("$l $r ${l - r + 1}")
//            _debug_println(".".repeat(i) + "#".repeat(K) + ".".repeat(N - K - i))
//        }
//        if (S[i] == '#') break
//    }
//    println(ans)
//}
