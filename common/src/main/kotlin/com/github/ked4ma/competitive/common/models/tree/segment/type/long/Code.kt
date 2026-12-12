package com.github.ked4ma.competitive.common.models.tree.segment.type.long

// RMQ: {a, b -> max(a, b)}
// RmQ: {a, b -> min(a, b)}
fun interface Op {
    operator fun invoke(a: Long, b: Long): Long
}

// RUQ: {x, m -> m}
// RAQ: {x, m -> x + m}
fun interface Mapping {
    operator fun invoke(x: Long, m: Long): Long
}

// RUQ: {m1, m2 -> m2}
// RAQ: {m1, m2 -> m1 + m2}
fun interface Composition {
    operator fun invoke(m1: Long, m2: Long): Long
}

// RAQ: {m, i -> m * i}
//      {m, i -> m} (default)
fun interface Propagation {
    operator fun invoke(f: Long, len: Int): Long
}
