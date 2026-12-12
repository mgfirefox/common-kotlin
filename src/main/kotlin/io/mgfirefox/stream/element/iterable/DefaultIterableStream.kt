package io.mgfirefox.stream.element.iterable

import io.mgfirefox.collection.iterable.ReadOnlyIterable
import io.mgfirefox.data.pair.Pair
import io.mgfirefox.stream.KCStream
import io.mgfirefox.stream.element.DefaultElementStream
import io.mgfirefox.stream.element.ElementStream
import io.mgfirefox.stream.element.JUSElementStream
import io.mgfirefox.stream.element.pair.DefaultPairStream
import io.mgfirefox.stream.element.pair.PairStream

class DefaultIterableStream<ElementT>(iterableStream: KCStream<ReadOnlyIterable<ElementT>>) :
    AbstractIterableStream<ElementT>(iterableStream) {
    constructor(iterableStream: JUSElementStream<ReadOnlyIterable<ElementT>>) : this(
        iterableStream.toList())

    override fun createDerived(
        stream: ElementStream<ReadOnlyIterable<ElementT>>
    ): IterableStream<ElementT> {
        return createIterable(stream.unwrapStream())
    }

    override fun <ElementT> create(stream: KCStream<ElementT>): ElementStream<ElementT> {
        return DefaultElementStream(stream)
    }

    override fun <FirstT, SecondT> createPair(
        stream: KCStream<Pair<FirstT, SecondT>>
    ): PairStream<FirstT, SecondT> {
        return DefaultPairStream(stream)
    }

    override fun <ElementT> createIterable(
        stream: KCStream<ReadOnlyIterable<ElementT>>
    ): IterableStream<ElementT> {
        return DefaultIterableStream(stream)
    }

    companion object {
        @JvmStatic
        fun <ElementT> fromIterable(
            iterable: ReadOnlyIterable<ReadOnlyIterable<ElementT>>
        ): DefaultIterableStream<ElementT> {
            return DefaultIterableStream(iterable)
        }
    }
}