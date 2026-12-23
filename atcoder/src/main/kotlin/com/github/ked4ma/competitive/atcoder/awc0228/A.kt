package com.github.ked4ma.competitive.atcoder.awc0228

import com.github.ked4ma.competitive.common.input.default.*

fun main() {
    val N = nextInt()
    val S = nextCharArray()
    var ans = 0
    for (c in S) {
        when (c) {
            'o' -> ans++
            'x' -> ans--
        }
    }
    println(ans)
}
