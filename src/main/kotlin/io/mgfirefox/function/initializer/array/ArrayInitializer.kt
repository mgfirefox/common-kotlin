@file:JvmName("ArrayInitializerUtility")

package io.mgfirefox.function.initializer.array

import io.mgfirefox.data.number.Integer32

typealias ArrayInitializer<ElementT> = (Integer32) -> ElementT

fun <ElementT> ArrayInitializer<ElementT>.unwrapArrayInitializer(): KArrayInitializer<ElementT> {
    return { index -> this(Integer32.of(index)) }
}