package io.mgfirefox.stream.generic.comparable

import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.stream.KSStream
import io.mgfirefox.stream.generic.AbstractGenericStream

abstract class AbstractComparableStream<ComparableT> protected constructor(
    private val comparableStream: KSStream<ComparableT>
) : AbstractGenericStream<ComparableT, ComparableStream<ComparableT>>(comparableStream),
    ComparableStream<ComparableT>
// @formatter:off
    where ComparableT : Comparable<ComparableT> { // @formatter:on
    final override fun sortAscending(): ComparableStream<ComparableT> {
        val sortedAscendingStream = createDerivedStream(comparableStream.sorted())

        return sortedAscendingStream
    }

    final override fun sortDescending(): ComparableStream<ComparableT> {
        val sortedDescendingStream = createDerivedStream(comparableStream.sortedDescending())

        return sortedDescendingStream
    }
}