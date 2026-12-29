package io.mgfirefox.stream.generic.pair

import io.mgfirefox.data.array.generic.Array
import io.mgfirefox.data.pair.Pair
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.KCStream
import io.mgfirefox.stream.generic.element.DefaultElementStream
import io.mgfirefox.stream.generic.element.ElementStream
import io.mgfirefox.stream.generic.iterable.DefaultIterableStream
import io.mgfirefox.stream.generic.iterable.IterableStream

class DefaultPairStream<FirstT, SecondT>(pairStream: KCStream<Pair<FirstT, SecondT>>) :
    AbstractPairStream<FirstT, SecondT>(pairStream) {
    override fun createDerivedStream(
        stream: KCStream<Pair<FirstT, SecondT>>
    ): PairStream<FirstT, SecondT> {
        return createPairStream(stream)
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
        fun <FirstT, SecondT> fromArray(
            array: Array<Pair<FirstT, SecondT>>
        ): DefaultPairStream<FirstT, SecondT> {
            return DefaultPairStream(array.unwrapArray().toList())
        }

        @JvmStatic
        fun <FirstT, SecondT> fromIterable(
            iterable: ReadOnlyIterable<Pair<FirstT, SecondT>>
        ): DefaultPairStream<FirstT, SecondT> {
            return DefaultPairStream(iterable)
        }
    }
}