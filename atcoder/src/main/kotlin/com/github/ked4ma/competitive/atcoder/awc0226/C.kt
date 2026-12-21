package com.github.ked4ma.competitive.atcoder.awc0226

import com.github.ked4ma.competitive.common.array.int.d1.*
import com.github.ked4ma.competitive.common.input.default.*
import com.github.ked4ma.competitive.common.list.int.dim.compress.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val (N, K) = nextIntList()
    val A = nextIntList().compress()

    val tArr = sizedIntArray(N, -1)
    var k = 0
    val q = ArrayDeque<Pair<Int, Int>>()
    var ans = 0
    for (i in 0 until N) {
        val a = A[i]
        if (tArr[a] != -1) {
            tArr[a] = i
            q.add(a to i)
        } else if (k < K) {
            tArr[a] = i
            q.add(a to i)
            k++
        } else {
            while (q.first().let { (b, j) -> tArr[b] != j }) q.removeFirst()
            val (b, _) = q.removeFirst()
            tArr[b] = -1
            tArr[a] = i
            q.add(a to i)
            ans++
        }
    }
    println(ans)
}
