package io.mgfirefox.stream.transform.iterable

import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.transform.TransformStream
import io.mgfirefox.stream.transform.element.ElementTransformStream

interface IterableTransformStream<out ElementT, out StreamT> :
    TransformStream<ReadOnlyIterable<ElementT>, StreamT>
// @formatter:off
    where StreamT : IterableTransformStream<ElementT, StreamT> { // @formatter:on
    fun flatten(): ElementTransformStream<ElementT, *>
}