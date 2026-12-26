package com.github.ked4ma.competitive.atcoder.abc489

import com.github.ked4ma.competitive.common.debug.*
import com.github.ked4ma.competitive.common.input.default.*
import com.github.ked4ma.competitive.common.list.int.bound.*
import com.github.ked4ma.competitive.common.repeat.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val (N, Q) = nextIntList()
    val (L, R) = times(N) {
        val (L, R) = nextIntList()
        L to R
    }.unzip().let { (L, R) -> L.sorted() to R.sorted() }
    repeat(Q) {
        val (S, E) = nextIntList()
        _debug_println("($S, $E): ${R.upperBound(S)} : ${N - L.lowerBound(E)}")
        println((R.upperBound(S) + (N - L.lowerBound(E))))
    }
}
