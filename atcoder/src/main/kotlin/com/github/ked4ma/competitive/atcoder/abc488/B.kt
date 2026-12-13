package com.github.ked4ma.competitive.atcoder.abc488

import com.github.ked4ma.competitive.common.input.default.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val S = nextCharArray()
    val set = mutableSetOf<Char>()
    val ans = StringBuilder()
    for (c in S) {
        if (c !in set) {
            ans.append(c)
        }
        set += c
    }
    println(ans)
}
