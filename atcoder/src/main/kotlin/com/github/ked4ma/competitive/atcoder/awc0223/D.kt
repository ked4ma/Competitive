package com.github.ked4ma.competitive.atcoder.awc0223

import com.github.ked4ma.competitive.common.debug.*
import com.github.ked4ma.competitive.common.input.default.*
import com.github.ked4ma.competitive.common.set.multi.*

fun main() {
    val Q = nextInt()
    val set = MultiSet<Long>()
    var rev = 0
    var c = 0L
    var c2 = 0L
    repeat(Q) {
        val data = nextLongList()
        when (data[0]) {
            1L -> {
                _debug_println("${data[1]} -> ${if (rev % 2 == 1) c2 - data[1] else c2 + data[1]} -> ${if (rev % 2 == 1) c - data[1] else c + data[1]} ($c, $c2)")
                set.add(if (rev % 2 == 1) c2 - data[1] else c2 + data[1])
            }

            2L -> {
                if (set.isEmpty()) return@repeat
                rev++
                c = 2 * data[1] - c
                c2 += if (rev % 2 == 1) 2 * data[1] else -2 * data[1]
            }

            3L -> {
                _debug_println("$c: $set ($rev)")
                val x = if (rev % 2 == 1) set.last() else set.first()
                set.remove(x)
                println(if (rev % 2 == 1) c - x else c + x)
            }
        }
        _debug_println(set)
//        _debug_println(c2)
    }
}
