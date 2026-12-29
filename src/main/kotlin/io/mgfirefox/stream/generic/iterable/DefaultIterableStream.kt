package io.mgfirefox.stream.generic.iterable

import io.mgfirefox.data.array.generic.Array
import io.mgfirefox.data.pair.Pair
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.KCStream
import io.mgfirefox.stream.generic.element.DefaultElementStream
import io.mgfirefox.stream.generic.element.ElementStream
import io.mgfirefox.stream.generic.pair.DefaultPairStream
import io.mgfirefox.stream.generic.pair.PairStream

class DefaultIterableStream<ElementT>(iterableStream: KCStream<ReadOnlyIterable<ElementT>>) :
    AbstractIterableStream<ElementT>(iterableStream) {
    override fun createDerivedStream(
        stream: KCStream<ReadOnlyIterable<ElementT>>
    ): IterableStream<ElementT> {
        return createIterableStream(stream)
    }

    override fun <ElementT> createElementStream(
        stream: KCStream<ElementT>
    ): ElementStream<ElementT> {
        return DefaultElementStream(stream)
    }

    override fun <FirstT, SecondT> createPairStream(
        stream: KCStream<Pair<FirstT, SecondT>>
    ): PairStream<FirstT, SecondT> {
        return DefaultPairStream(stream)
    }

    override fun <ElementT> createIterableStream(
        stream: KCStream<ReadOnlyIterable<ElementT>>
    ): IterableStream<ElementT> {
        return DefaultIterableStream(stream)
    }

    companion object {
        @JvmStatic
        fun <ElementT> fromArray(
            array: Array<ReadOnlyIterable<ElementT>>
        ): DefaultIterableStream<ElementT> {
            return DefaultIterableStream(array.unwrapArray().toList())
        }

        @JvmStatic
        fun <ElementT> fromIterable(
            iterable: ReadOnlyIterable<ReadOnlyIterable<ElementT>>
        ): DefaultIterableStream<ElementT> {
            return DefaultIterableStream(iterable)
        }
    }
}