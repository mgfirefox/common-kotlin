package io.mgfirefox.stream.generic.iterable

import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.KCStream
import io.mgfirefox.stream.generic.AbstractGenericStream
import io.mgfirefox.stream.generic.element.ElementStream

abstract class AbstractIterableStream<ElementT> protected constructor(
    private val iterableStream: KCStream<ReadOnlyIterable<ElementT>>
) : AbstractGenericStream<ReadOnlyIterable<ElementT>, IterableStream<ElementT>>(iterableStream),
    IterableStream<ElementT> {
    final override fun flatten(): ElementStream<ElementT> {
        return createElementStream(iterableStream.flatten())
    }
}