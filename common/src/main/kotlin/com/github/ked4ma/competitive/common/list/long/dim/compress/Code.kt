package com.github.ked4ma.competitive.common.list.long.dim.compress

// compress list values to size relationship
@Deprecated(
    "This method will affect to the performance.",
    replaceWith = ReplaceWith(expression = "Compress()")
)
fun List<Long>.compress(): List<Int> {
    val xs = this.sorted().distinct()
    return buildList {
        for (x in this@compress) {
            add(xs.binarySearch(x))
        }
    }
}
