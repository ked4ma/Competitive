package com.github.ked4ma.competitive.atcoder.abc488

import com.github.ked4ma.competitive.common.boolean.*
import com.github.ked4ma.competitive.common.input.default.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val S = next()
    val T = next()
    val U = next()
    println(((U[0] in S) && U[1] in T).toYesNo())
}
