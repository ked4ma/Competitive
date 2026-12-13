package com.github.ked4ma.competitive.common.list.long.dim.compress.cc

class Compress {
    private var init = false
    private val sx = mutableListOf<Long>()

    private fun init() {
        sx.sort()
        for (i in (1 until sx.size).reversed()) {
            if (sx[i] == sx[i - 1]) sx.removeAt(i)
        }
        init = true
    }

    fun add(x: Long) {
        sx.add(x)
    }

    // get compressed value from original value
    fun get(x: Long): Int {
        if (!init) init()
        return sx.binarySearch(x)
    }

    // get original value from compressed value
    operator fun get(i: Int): Long {
        if (!init) init()
        return sx[i]
    }
}
