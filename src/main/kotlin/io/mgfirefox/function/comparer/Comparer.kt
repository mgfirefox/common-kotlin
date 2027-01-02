@file:JvmName("ComparerUtility")

package io.mgfirefox.function.comparer

import io.mgfirefox.data.number.Integer32
import io.mgfirefox.`object`.comparator.KComparator
import io.mgfirefox.`object`.comparator.KWriteOnlyComparator

typealias Comparer<ElementT> = (ElementT, ElementT) -> Integer32

fun <ElementT, ComparerT> wrapComparer(
    comparer: ComparerT
): Comparer<ElementT>
// @formatter:off
    where ComparerT : KWriteOnlyComparator<ElementT> { // @formatter:on
    return { element, other -> Integer32.of(comparer.compare(element, other)) }
}

fun <ElementT, ComparerT> ComparerT.unwrapComparer(): KComparator<ElementT>
// @formatter:off
    where ComparerT : Comparer<ElementT> { // @formatter:on
    return { element, other -> this(element, other).unwrapInteger32() }
}