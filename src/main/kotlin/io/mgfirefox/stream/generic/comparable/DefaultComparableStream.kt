package io.mgfirefox.stream.generic.comparable

import io.mgfirefox.data.array.generic.Array
import io.mgfirefox.data.pair.Pair
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.KSStream
import io.mgfirefox.stream.generic.element.DefaultElementStream
import io.mgfirefox.stream.generic.element.ElementStream
import io.mgfirefox.stream.generic.iterable.DefaultIterableStream
import io.mgfirefox.stream.generic.iterable.IterableStream
import io.mgfirefox.stream.generic.pair.DefaultPairStream
import io.mgfirefox.stream.generic.pair.PairStream

class DefaultComparableStream<ComparableT>(comparableStream: KSStream<ComparableT>) :
    AbstractComparableStream<ComparableT>(comparableStream)
// @formatter:off
    where ComparableT : Comparable<ComparableT> { // @formatter:on
    override fun createDerivedStream(stream: KSStream<ComparableT>): ComparableStream<ComparableT> {
        return createComparableStream(stream)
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
        fun <ComparableT> fromArray(array: Array<ComparableT>): DefaultComparableStream<ComparableT>
        // @formatter:off
            where ComparableT : Comparable<ComparableT> { // @formatter:on
            return DefaultComparableStream(array.unwrapArray().asSequence())
        }

        @JvmStatic
        fun <ComparableT> fromIterable(
            iterable: ReadOnlyIterable<ComparableT>
        ): DefaultComparableStream<ComparableT>
        // @formatter:off
            where ComparableT : Comparable<ComparableT> { // @formatter:on
            return DefaultComparableStream(iterable.unwrapReadOnlyIterable().asSequence())
        }
    }
}