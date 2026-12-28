package io.mgfirefox.stream.element.iterable

import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.convert.iterable.IterableConvertStream
import io.mgfirefox.stream.element.ElementStream
import io.mgfirefox.stream.filter.iterable.IterableFilterStream
import io.mgfirefox.stream.order.iterable.IterableOrderStream
import io.mgfirefox.stream.transform.iterable.IterableTransformStream

interface IterableStream<ElementT, out StreamT> :
    ElementStream<ReadOnlyIterable<ElementT>, StreamT>, IterableTransformStream<ElementT, StreamT>,
    IterableFilterStream<ElementT, StreamT>, IterableOrderStream<ElementT, StreamT>,
    IterableConvertStream<ElementT, StreamT>
// @formatter:off
    where StreamT : IterableStream<ElementT, StreamT> { // @formatter:on
    override fun flatten(): ElementStream<ElementT, *>
}