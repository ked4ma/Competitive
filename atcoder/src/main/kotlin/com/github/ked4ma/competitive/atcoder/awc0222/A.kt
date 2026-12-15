package com.github.ked4ma.competitive.atcoder.awc0222

import com.github.ked4ma.competitive.common.input.default.*

fun main() {
    val N = nextInt()
    val A = nextIntList()
    var t = 0
    var a = 0
    for (n in A) {
        if (n == 1) {
            t++
        } else {
            a++
        }
    }
    println(
        when {
            t > a -> "Takahashi"
            t < a -> "Aoki"
            else -> "Draw"
        }
    )
}
