package com.github.ked4ma.competitive.atcoder.awc0216

import com.github.ked4ma.competitive.common.debug._debug_println
import com.github.ked4ma.competitive.common.input.default.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val (H, W) = nextIntList()
    var ans = 0
    repeat(H) {
        var b = 0
        var w = 0
        for (c in next()) {
            when (c) {
                'B' -> b++
                'W' -> w++
            }
        }
        if (b > w) ans++
    }
    println(ans)
}
