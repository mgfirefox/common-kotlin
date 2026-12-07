@file:JvmName("ArrayInitializerUtility")

package io.mgfirefox.function.initializer.array

import io.mgfirefox.data.number.Integer32

typealias ArrayInitializer<ElementT> = (Integer32) -> ElementT

fun <ElementT> KArrayInitializer<ElementT>.wrapArrayInitializer(): ArrayInitializer<ElementT> {
    return { index -> this(index.unwrapInteger32()) }
}

fun <ElementT> ArrayInitializer<ElementT>.unwrapArrayInitializer(): KArrayInitializer<ElementT> {
    return { index -> this(Integer32.of(index)) }
}