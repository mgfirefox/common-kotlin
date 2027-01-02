package io.mgfirefox.stream.generic

import io.mgfirefox.collection.array.FixedArray
import io.mgfirefox.collection.list.ArrayList
import io.mgfirefox.collection.set.LinkedHashSet
import io.mgfirefox.data.array.generic.Array
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.pair.Pair
import io.mgfirefox.data.pair.with
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.function.mapper.Mapper
import io.mgfirefox.function.mapper.unwrapMapper
import io.mgfirefox.function.predicate.Predicate
import io.mgfirefox.function.predicate.unwrapPredicate
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.comparator.WriteOnlyComparator
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.`object`.iterator.KCReadOnlyIterator
import io.mgfirefox.stream.KSStream
import io.mgfirefox.stream.Stream
import io.mgfirefox.stream.generic.comparable.ComparableStream
import io.mgfirefox.stream.generic.element.ElementStream
import io.mgfirefox.stream.generic.iterable.IterableStream
import io.mgfirefox.stream.generic.pair.PairStream
import io.mgfirefox.utility.validation.validateNonNegative

abstract class AbstractGenericStream<ElementT, out StreamT> protected constructor(
    private val genericStream: KSStream<ElementT>
) : GenericStream<ElementT, StreamT>
// @formatter:off
    where StreamT : GenericStream<ElementT, StreamT> { // @formatter:on
    final override fun <ResultT> map(mapper: Mapper<ElementT, ResultT>): ElementStream<ResultT> {
        val elementStream = createElementStream(mapStream(mapper))

        return elementStream
    }

    final override fun <ResultT, OtherT> mapToPair(
        mapper: Mapper<ElementT, Pair<ResultT, OtherT>>
    ): PairStream<ResultT, OtherT> {
        val pairStream = createPairStream(mapStream(mapper))

        return pairStream
    }

    final override fun <ResultT, OtherT> mapToPair(
        mapper: Mapper<ElementT, ResultT>, otherMapper: Mapper<ElementT, OtherT>
    ): PairStream<ResultT, OtherT> {
        return mapToPair { element -> mapper(element) with otherMapper(element) }
    }

    final override fun <ResultT> mapToIterable(
        mapper: Mapper<ElementT, ReadOnlyIterable<ResultT>>
    ): IterableStream<ResultT> {
        val iterableStream = createIterableStream(mapStream(mapper))

        return iterableStream
    }

    final override fun <ResultT> mapToComparable(
        mapper: Mapper<ElementT, ResultT>
    ): ComparableStream<ResultT>
    // @formatter:off
        where ResultT : Comparable<ResultT> { // @formatter:on
        val comparableStream = createComparableStream(mapStream(mapper))

        return comparableStream
    }

    final override fun <OtherT> zip(other: Stream<OtherT, *>): PairStream<ElementT, OtherT> {
        val zippedStream =
            createElementStream(genericStream.zip(other.unwrapStream())).mapToPair { pair ->
                Pair(pair)
            }

        return zippedStream
    }

    final override fun filter(predicate: Predicate<ElementT>): StreamT {
        return createDerivedStream(genericStream.filter(predicate.unwrapPredicate()))
    }

    final override fun exclude(predicate: Predicate<ElementT>): StreamT {
        val streamWithoutExcludedElements =
            createDerivedStream(genericStream.filterNot(predicate.unwrapPredicate()))

        return streamWithoutExcludedElements
    }

    final override fun distinct(): StreamT {
        return createDerivedStream(genericStream.distinct())
    }

    final override fun take(count: Integer32): StreamT {
        count.validateNonNegative(Utf16String.of("count"))

        return createDerivedStream(genericStream.take(count.unwrapInteger32()))
    }

    final override fun takeWhile(predicate: Predicate<ElementT>): StreamT {
        return createDerivedStream(genericStream.takeWhile(predicate.unwrapPredicate()))
    }

    final override fun takeUntil(predicate: Predicate<ElementT>): StreamT {
        val streamWithTakenElementsUntilTrue = takeWhile { element -> !predicate(element) }

        return streamWithTakenElementsUntilTrue
    }

    final override fun drop(count: Integer32): StreamT {
        count.validateNonNegative(Utf16String.of("count"))

        return createDerivedStream(genericStream.drop(count.unwrapInteger32()))
    }

    final override fun dropWhile(predicate: Predicate<ElementT>): StreamT {
        return createDerivedStream(genericStream.dropWhile(predicate.unwrapPredicate()))
    }

    final override fun dropUntil(predicate: Predicate<ElementT>): StreamT {
        val streamWithoutDroppedElementsUntilTrue = dropWhile { element -> !predicate(element) }

        return streamWithoutDroppedElementsUntilTrue
    }

    final override fun sortWith(comparator: WriteOnlyComparator<ElementT>): StreamT {
        val sortedStream =
            createDerivedStream(genericStream.sortedWith(comparator.unwrapWriteOnlyComparator()))

        return sortedStream
    }

    final override fun reverse(): StreamT {
        val reversedStream = createDerivedStream(genericStream.toList().asReversed().asSequence())

        return reversedStream
    }

    final override fun shuffle(): StreamT {
        val shuffledStream = createDerivedStream(genericStream.shuffled())

        return shuffledStream
    }

    final override fun unwrapStream(): KSStream<ElementT> {
        return genericStream
    }

    final override fun toArray(): Array<ElementT> {
        val count = Integer32.of(genericStream.count())
        val iterator: KCReadOnlyIterator<ElementT> = genericStream.iterator()

        return Array(count) { iterator.next() }
    }

    final override fun toFixedArray(): FixedArray<ElementT> {
        val fixedArray = FixedArray(genericStream.toList())

        return fixedArray
    }

    final override fun toArrayList(): ArrayList<ElementT> {
        val arrayList = ArrayList(genericStream.toList())

        return arrayList
    }

    final override fun toLinkedHashSet(): LinkedHashSet<ElementT> {
        val linkedHashSet = LinkedHashSet(genericStream.toSet())

        return linkedHashSet
    }

    protected abstract fun createDerivedStream(stream: KSStream<ElementT>): StreamT

    protected abstract fun <ElementT> createElementStream(
        elementStream: KSStream<ElementT>
    ): ElementStream<ElementT>

    protected abstract fun <FirstT, SecondT> createPairStream(
        pairStream: KSStream<Pair<FirstT, SecondT>>
    ): PairStream<FirstT, SecondT>

    protected abstract fun <ElementT> createIterableStream(
        iterableStream: KSStream<ReadOnlyIterable<ElementT>>
    ): IterableStream<ElementT>

    protected abstract fun <ElementT> createComparableStream(
        comparableStream: KSStream<ElementT>
    ): ComparableStream<ElementT>
    // @formatter:off
        where ElementT : Comparable<ElementT> // @formatter:on

    private fun <ResultT> mapStream(mapper: Mapper<ElementT, ResultT>): KSStream<ResultT> {
        val mappedStream = genericStream.map(mapper.unwrapMapper())

        return mappedStream
    }
}