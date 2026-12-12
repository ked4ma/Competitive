package com.github.ked4ma.competitive.common.models.tree.segment.type.general

// RMQ: {a, b -> max(a, b)}
// RmQ: {a, b -> min(a, b)}
fun interface Op<S> {
    operator fun invoke(a: S, b: S): S
}

// RUQ: {x, m -> m}
// RAQ: {x, m -> x + m}
fun interface Mapping<S, F> {
    operator fun invoke(x: S, m: F): S
}

// RUQ: {m1, m2 -> m2}
// RAQ: {m1, m2 -> m1 + m2}
fun interface Composition<F> {
    operator fun invoke(m1: F, m2: F): F
}

// RAQ: {m, i -> m * i}
//      {m, i -> m} (default)
fun interface Propagation<F> {
    operator fun invoke(f: F, len: Int): F
}
