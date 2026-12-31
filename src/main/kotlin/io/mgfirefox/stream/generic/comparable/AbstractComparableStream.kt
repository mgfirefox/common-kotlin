package io.mgfirefox.stream.generic.comparable

import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.stream.KSStream
import io.mgfirefox.stream.generic.AbstractGenericStream

abstract class AbstractComparableStream<ElementT> protected constructor(
    private val comparableStream: KSStream<ElementT>
) : AbstractGenericStream<ElementT, ComparableStream<ElementT>>(comparableStream),
    ComparableStream<ElementT>
// @formatter:off
    where ElementT : Comparable<ElementT> { // @formatter:on
    final override fun sortAscending(): ComparableStream<ElementT> {
        val sortedAscendingStream = createDerivedStream(comparableStream.sorted())

        return sortedAscendingStream
    }

    final override fun sortDescending(): ComparableStream<ElementT> {
        val sortedDescendingStream = createDerivedStream(comparableStream.sortedDescending())

        return sortedDescendingStream
    }
}