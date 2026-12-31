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

class DefaultComparableStream<ElementT>(comparableStream: KSStream<ElementT>) :
    AbstractComparableStream<ElementT>(comparableStream)
// @formatter:off
    where ElementT : Comparable<ElementT> { // @formatter:on
    override fun createDerivedStream(stream: KSStream<ElementT>): ComparableStream<ElementT> {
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

    override fun <ElementT> createComparableStream(
        comparableStream: KSStream<ElementT>
    ): ComparableStream<ElementT>
    // @formatter:off
        where ElementT : Comparable<ElementT> { // @formatter:on
        return DefaultComparableStream(comparableStream)
    }

    companion object {
        @JvmStatic
        fun <ElementT> fromArray(array: Array<ElementT>): DefaultComparableStream<ElementT>
        // @formatter:off
            where ElementT : Comparable<ElementT> { // @formatter:on
            return DefaultComparableStream(array.unwrapArray().asSequence())
        }

        @JvmStatic
        fun <ElementT> fromIterable(
            iterable: ReadOnlyIterable<ElementT>
        ): DefaultComparableStream<ElementT>
        // @formatter:off
            where ElementT : Comparable<ElementT> { // @formatter:on
            return DefaultComparableStream(iterable.unwrapReadOnlyIterable().asSequence())
        }
    }
}