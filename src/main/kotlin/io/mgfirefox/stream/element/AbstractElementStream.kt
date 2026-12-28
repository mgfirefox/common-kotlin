package io.mgfirefox.stream.element

import io.mgfirefox.collection.array.FixedArray
import io.mgfirefox.collection.list.ArrayList
import io.mgfirefox.collection.set.LinkedHashSet
import io.mgfirefox.data.array.`object`.Array
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.pair.Pair
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.function.mapper.Mapper
import io.mgfirefox.function.predicate.Predicate
import io.mgfirefox.function.predicate.unwrapPredicate
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.`object`.iterator.KCReadOnlyIterator
import io.mgfirefox.stream.JUSStream
import io.mgfirefox.stream.KCStream
import io.mgfirefox.stream.Stream
import io.mgfirefox.stream.element.iterable.IterableStream
import io.mgfirefox.stream.element.pair.PairStream
import io.mgfirefox.utility.validation.validateNonNegative

abstract class AbstractElementStream<ElementT, out StreamT> protected constructor(
    private val elementStream: KCStream<ElementT>
) : ElementStream<ElementT, StreamT>
// @formatter:off
    where StreamT : ElementStream<ElementT, StreamT> { // @formatter:on
    protected constructor(elementStream: JUSElementStream<ElementT>) : this(elementStream.toList())

    override fun <ResultT> map(mapper: Mapper<ElementT, ResultT>): ElementStream<ResultT, *> {
        return create(mapStream(mapper))
    }

    override fun <ResultT, OtherT> mapToPair(
        mapper: Mapper<ElementT, Pair<ResultT, OtherT>>
    ): PairStream<ResultT, OtherT, *> {
        return createPair(elementStream.map(mapper))
    }

    override fun <ResultT, OtherT> mapToPair(
        mapper: Mapper<ElementT, ResultT>, otherMapper: Mapper<ElementT, OtherT>
    ): PairStream<ResultT, OtherT, *> {
        return mapToPair { element -> Pair(mapper(element), otherMapper(element)) }
    }

    override fun <ResultT> mapToIterable(
        mapper: Mapper<ElementT, ReadOnlyIterable<ResultT>>
    ): IterableStream<ResultT, *> {
        return createIterable(elementStream.map(mapper))
    }

    override fun <OtherT> zip(other: Stream<OtherT, *>): PairStream<ElementT, OtherT, *> {
        val zippedStream =
            create(elementStream.zip(other.unwrapStream())).mapToPair { pair -> Pair(pair) }

        return zippedStream
    }

    final override fun filter(predicate: Predicate<ElementT>): StreamT {
        return createDerived(elementStream.filter(predicate.unwrapPredicate()))
    }

    final override fun exclude(predicate: Predicate<ElementT>): StreamT {
        val streamWithoutExcludedElements =
            createDerived(elementStream.filterNot(predicate.unwrapPredicate()))

        return streamWithoutExcludedElements
    }

    final override fun distinct(): StreamT {
        return createDerived(elementStream.distinct())
    }

    final override fun take(count: Integer32): StreamT {
        count.validateNonNegative(Utf16String.of("count"))

        return createDerived(elementStream.take(count.unwrapInteger32()))
    }

    final override fun takeWhile(predicate: Predicate<ElementT>): StreamT {
        return createDerived(elementStream.takeWhile(predicate.unwrapPredicate()))
    }

    final override fun takeUntil(predicate: Predicate<ElementT>): StreamT {
        val streamWithElementsUntilTrue = takeWhile { element -> !predicate(element) }

        return streamWithElementsUntilTrue
    }

    final override fun drop(count: Integer32): StreamT {
        count.validateNonNegative(Utf16String.of("count"))

        return createDerived(elementStream.drop(count.unwrapInteger32()))
    }

    final override fun dropWhile(predicate: Predicate<ElementT>): StreamT {
        return createDerived(elementStream.dropWhile(predicate.unwrapPredicate()))
    }

    final override fun dropUntil(predicate: Predicate<ElementT>): StreamT {
        val streamWithoutDroppedElementsUntilTrue = dropWhile { element -> !predicate(element) }

        return streamWithoutDroppedElementsUntilTrue
    }

    final override fun reverse(): StreamT {
        val reversedStream = createDerived(elementStream.reversed())

        return reversedStream
    }

    final override fun shuffle(): StreamT {
        val shuffledStream = createDerived(elementStream.shuffled())

        return shuffledStream
    }

    final override fun unwrapStream(): KCStream<ElementT> {
        return elementStream
    }

    final override fun unwrapJavaStream(): JUSStream<ElementT, *> {
        return unwrapJavaElementStream()
    }

    final override fun unwrapJavaElementStream(): JUSElementStream<ElementT> {
        return elementStream.toList().stream()
    }

    final override fun toArray(): Array<ElementT> {
        val count = Integer32.of(elementStream.count())
        val iterator: KCReadOnlyIterator<ElementT> = elementStream.iterator()

        return Array(count) { iterator.next() }
    }

    final override fun toFixedArray(): FixedArray<ElementT> {
        val fixedArray = FixedArray(elementStream.toList())

        return fixedArray
    }

    final override fun toArrayList(): ArrayList<ElementT> {
        val arrayList = ArrayList(elementStream.toList())

        return arrayList
    }

    final override fun toLinkedHashSet(): LinkedHashSet<ElementT> {
        val linkedHashSet = LinkedHashSet(elementStream.toSet())

        return linkedHashSet
    }

    protected abstract fun createDerived(stream: KCStream<ElementT>): StreamT

    protected abstract fun <ElementT> create(stream: KCStream<ElementT>): ElementStream<ElementT, *>

    protected abstract fun <FirstT, SecondT> createPair(
        stream: KCStream<Pair<FirstT, SecondT>>
    ): PairStream<FirstT, SecondT, *>

    protected abstract fun <ElementT> createIterable(
        stream: KCStream<ReadOnlyIterable<ElementT>>
    ): IterableStream<ElementT, *>

    private fun <ResultT> mapStream(mapper: Mapper<ElementT, ResultT>): KCStream<ResultT> {
        val mappedStream = elementStream.map(mapper)

        return mappedStream
    }
}