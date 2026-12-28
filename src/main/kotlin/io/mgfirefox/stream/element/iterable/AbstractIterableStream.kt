package io.mgfirefox.stream.element.iterable

import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.KCStream
import io.mgfirefox.stream.element.AbstractElementStream
import io.mgfirefox.stream.element.ElementStream
import io.mgfirefox.stream.element.JUSElementStream

abstract class AbstractIterableStream<ElementT, out StreamT> protected constructor(
    private val iterableStream: KCStream<ReadOnlyIterable<ElementT>>
) : AbstractElementStream<ReadOnlyIterable<ElementT>, StreamT>(iterableStream),
    IterableStream<ElementT, StreamT>
// @formatter:off
    where StreamT : IterableStream<ElementT, StreamT> { // @formatter:on
    protected constructor(iterableStream: JUSElementStream<ReadOnlyIterable<ElementT>>) : this(
        iterableStream.toList())

    final override fun flatten(): ElementStream<ElementT, *> {
        return create(iterableStream.flatten())
    }
}