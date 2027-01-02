package io.mgfirefox.stream.generic.element

import io.mgfirefox.`object`.comparator.WriteOnlyComparator
import io.mgfirefox.stream.KSStream
import io.mgfirefox.stream.generic.AbstractGenericStream

abstract class AbstractElementStream<ElementT> protected constructor(
    private val elementStream: KSStream<ElementT>
) : AbstractGenericStream<ElementT, ElementStream<ElementT>>(elementStream),
    ElementStream<ElementT> {
    override fun sortWith(comparator: WriteOnlyComparator<ElementT>): ElementStream<ElementT> {
        val sortedStream =
            createElementStream(elementStream.sortedWith(comparator.unwrapWriteOnlyComparator()))

        return sortedStream
    }
}