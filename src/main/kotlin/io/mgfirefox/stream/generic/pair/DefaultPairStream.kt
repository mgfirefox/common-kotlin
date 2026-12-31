package io.mgfirefox.stream.generic.pair

import io.mgfirefox.data.array.generic.Array
import io.mgfirefox.data.pair.Pair
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.KSStream
import io.mgfirefox.stream.generic.comparable.ComparableStream
import io.mgfirefox.stream.generic.comparable.DefaultComparableStream
import io.mgfirefox.stream.generic.element.DefaultElementStream
import io.mgfirefox.stream.generic.element.ElementStream
import io.mgfirefox.stream.generic.iterable.DefaultIterableStream
import io.mgfirefox.stream.generic.iterable.IterableStream

class DefaultPairStream<FirstT, SecondT>(pairStream: KSStream<Pair<FirstT, SecondT>>) :
    AbstractPairStream<FirstT, SecondT>(pairStream) {
    override fun createDerivedStream(
        stream: KSStream<Pair<FirstT, SecondT>>
    ): PairStream<FirstT, SecondT> {
        return createPairStream(stream)
    }

    override fun <ElementT> createElementStream(
        stream: KSStream<ElementT>
    ): ElementStream<ElementT> {
        return DefaultElementStream(stream)
    }

    override fun <FirstT, SecondT> createPairStream(
        stream: KSStream<Pair<FirstT, SecondT>>
    ): PairStream<FirstT, SecondT> {
        return DefaultPairStream(stream)
    }

    override fun <ElementT> createIterableStream(
        stream: KSStream<ReadOnlyIterable<ElementT>>
    ): IterableStream<ElementT> {
        return DefaultIterableStream(stream)
    }

    override fun <ComparableT> createComparableStream(
        stream: KSStream<ComparableT>
    ): ComparableStream<ComparableT>
    // @formatter:off
        where ComparableT : Comparable<ComparableT> { // @formatter:on
        return DefaultComparableStream(stream)
    }

    companion object {
        @JvmStatic
        fun <FirstT, SecondT> fromArray(
            array: Array<Pair<FirstT, SecondT>>
        ): DefaultPairStream<FirstT, SecondT> {
            return DefaultPairStream(array.unwrapArray().asSequence())
        }

        @JvmStatic
        fun <FirstT, SecondT> fromIterable(
            iterable: ReadOnlyIterable<Pair<FirstT, SecondT>>
        ): DefaultPairStream<FirstT, SecondT> {
            return DefaultPairStream(iterable.unwrapReadOnlyIterable().asSequence())
        }
    }
}