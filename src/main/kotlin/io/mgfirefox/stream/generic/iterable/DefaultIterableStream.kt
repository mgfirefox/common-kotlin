package io.mgfirefox.stream.generic.iterable

import io.mgfirefox.data.array.generic.Array
import io.mgfirefox.data.pair.Pair
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.KSStream
import io.mgfirefox.stream.generic.comparable.ComparableStream
import io.mgfirefox.stream.generic.comparable.DefaultComparableStream
import io.mgfirefox.stream.generic.element.DefaultElementStream
import io.mgfirefox.stream.generic.element.ElementStream
import io.mgfirefox.stream.generic.pair.DefaultPairStream
import io.mgfirefox.stream.generic.pair.PairStream

class DefaultIterableStream<ElementT>(iterableStream: KSStream<ReadOnlyIterable<ElementT>>) :
    AbstractIterableStream<ElementT>(iterableStream) {
    override fun createDerivedStream(
        stream: KSStream<ReadOnlyIterable<ElementT>>
    ): IterableStream<ElementT> {
        return createIterableStream(stream)
    }

    override fun <ElementT> createElementStream(
        elementStream: KSStream<ElementT>
    ): ElementStream<ElementT> {
        return DefaultElementStream(elementStream)
    }

    override fun <FirstT, SecondT> createPairStream(
        pairStream: KSStream<Pair<FirstT, SecondT>>
    ): PairStream<FirstT, SecondT> {
        return DefaultPairStream(pairStream)
    }

    override fun <ElementT> createIterableStream(
        iterableStream: KSStream<ReadOnlyIterable<ElementT>>
    ): IterableStream<ElementT> {
        return DefaultIterableStream(iterableStream)
    }

    override fun <ComparableT> createComparableStream(
        comparableStream: KSStream<ComparableT>
    ): ComparableStream<ComparableT>
    // @formatter:off
        where ComparableT : Comparable<ComparableT> { // @formatter:on
        return DefaultComparableStream(comparableStream)
    }

    companion object {
        @JvmStatic
        fun <ElementT> fromArray(
            array: Array<ReadOnlyIterable<ElementT>>
        ): DefaultIterableStream<ElementT> {
            return DefaultIterableStream(array.unwrapArray().asSequence())
        }

        @JvmStatic
        fun <ElementT> fromIterable(
            iterable: ReadOnlyIterable<ReadOnlyIterable<ElementT>>
        ): DefaultIterableStream<ElementT> {
            return DefaultIterableStream(iterable.unwrapReadOnlyIterable().asSequence())
        }
    }
}