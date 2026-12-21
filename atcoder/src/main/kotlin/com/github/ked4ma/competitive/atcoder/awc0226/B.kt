package com.github.ked4ma.competitive.atcoder.awc0226

import com.github.ked4ma.competitive.common.input.default.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val L = nextInt()
    val S = nextCharArray()
    var ans = 0
    if (S.size >= L) ans++
    run {
        var uc = 0
        var lc = 0
        var nc = 0
        for (c in S) {
            when (c) {
                in 'A'..'Z' -> uc++
                in 'a'..'z' -> lc++
                in '0'..'9' -> nc++
            }
        }
        if (uc > 0) ans++
        if (lc > 0) ans++
        if (nc > 0) ans++
    }
    println(ans)
}
