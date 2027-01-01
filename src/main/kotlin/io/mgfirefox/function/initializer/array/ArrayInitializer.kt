@file:JvmName("ArrayInitializerUtility")

package io.mgfirefox.function.initializer.array

import io.mgfirefox.data.number.Integer32

typealias ArrayInitializer<ElementT> = (Integer32) -> ElementT

fun <ElementT, InitializerT> wrapArrayInitializer(
    arrayInitializer: InitializerT
): ArrayInitializer<ElementT>
// @formatter:off
    where InitializerT : KArrayInitializer<ElementT> { // @formatter:on
    return { index -> arrayInitializer(index.unwrapInteger32()) }
}

fun <ElementT, InitializerT> InitializerT.unwrapArrayInitializer(): KArrayInitializer<ElementT>
// @formatter:off
    where InitializerT : ArrayInitializer<ElementT> { // @formatter:on
    return { index -> this(Integer32.of(index)) }
}