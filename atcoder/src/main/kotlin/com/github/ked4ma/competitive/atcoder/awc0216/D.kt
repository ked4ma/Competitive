package com.github.ked4ma.competitive.atcoder.awc0216

import com.github.ked4ma.competitive.common.array.int.d1.*
import com.github.ked4ma.competitive.common.debug.*
import com.github.ked4ma.competitive.common.input.default.*
import com.github.ked4ma.competitive.common.number.inf.*
import com.github.ked4ma.competitive.common.repeat.*

// make run <TASK: A/B/...> [BRANCH=contest/<CONTEST: abc000>]
fun main() {
    val N = nextInt()
    val XY = times(N) {
        val (X, Y) = nextIntList()
        X to Y
    }
    val xMap = mutableMapOf<Int, MutableSet<Int>>()
    val yMap = mutableMapOf<Int, MutableSet<Int>>()
    for (i in 0 until N) {
        val (x, y) = XY[i]
        xMap.putIfAbsent(x, mutableSetOf())
        xMap.getValue(x).add(i)
        yMap.putIfAbsent(y, mutableSetOf())
        yMap.getValue(y).add(i)
    }
    _debug_println(xMap)
    _debug_println(yMap)
    val arr = sizedIntArray(N, INT_INF)
    arr[0] = 0
    val q = ArrayDeque<Int>()
    q.add(0)
    while (q.isNotEmpty()) {
        val u = q.removeFirst()
        val (ux, uy) = XY[u]
        val xSet = mutableSetOf<Int>()
        for (v in xMap.getValue(ux)) {
            if (arr[v] != INT_INF) continue
            arr[v] = arr[u] + 1
            q.add(v)
            xSet.add(v)
        }
        val ySet = mutableSetOf<Int>()
        for (v in yMap.getValue(uy)) {
            if (arr[v] != INT_INF) continue
            arr[v] = arr[u] + 1
            q.add(v)
            ySet.add(v)
        }
        xMap.getValue(ux).remove(u)
        for (v in xSet) xMap.getValue(ux).remove(v)
        yMap.getValue(uy).remove(u)
        for (v in ySet) yMap.getValue(uy).remove(v)
        _debug_println(arr)
    }
    var ans = arr[N - 1]
    if (ans == INT_INF) ans = -1
    println(ans)
}
