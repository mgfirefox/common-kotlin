package io.mgfirefox.stream.element

import io.mgfirefox.collection.array.FixedArray
import io.mgfirefox.collection.iterable.ReadOnlyIterable
import io.mgfirefox.collection.iterator.KCReadOnlyIterator
import io.mgfirefox.collection.list.ArrayList
import io.mgfirefox.collection.list.KCReadOnlyList
import io.mgfirefox.collection.set.KCReadOnlySet
import io.mgfirefox.collection.set.LinkedHashSet
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.pair.Pair
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.argument.ArgumentNotValidException
import io.mgfirefox.function.mapper.Mapper
import io.mgfirefox.function.predicate.Predicate
import io.mgfirefox.stream.KCStream
import io.mgfirefox.stream.Stream
import io.mgfirefox.stream.element.iterable.IterableStream
import io.mgfirefox.stream.element.pair.PairStream

abstract class AbstractElementStream<ElementT> protected constructor(
    private val stream: KCStream<ElementT>
) : ElementStream<ElementT> {
    override fun <ResultT> map(mapper: Mapper<ElementT, ResultT>): ElementStream<ResultT> {
        return create(stream.map(mapper))
    }

    override fun <FirstT, SecondT> mapToPair(
        mapper: Mapper<ElementT, Pair<FirstT, SecondT>>
    ): PairStream<FirstT, SecondT> {
        return createPair(map(mapper).unwrapStream())
    }

    override fun <FirstT, SecondT> mapToPair(
        firstMapper: Mapper<ElementT, FirstT>, secondMapper: Mapper<ElementT, SecondT>
    ): PairStream<FirstT, SecondT> {
        return mapToPair { element -> Pair(firstMapper(element), secondMapper(element)) }
    }

    override fun <ResultT> mapToIterable(
        mapper: Mapper<ElementT, ReadOnlyIterable<ResultT>>
    ): IterableStream<ResultT> {
        return createIterable(map(mapper).unwrapStream())
    }

    override fun <OtherT> zip(other: Stream<OtherT>): PairStream<ElementT, OtherT> {
        val zippedStream = create(stream.zip(other.unwrapStream())).mapToPair { pair -> Pair(pair) }

        return zippedStream
    }

    override fun filter(predicate: Predicate<ElementT>): ElementStream<ElementT> {
        return create(stream.filter(predicate))
    }

    override fun exclude(predicate: Predicate<ElementT>): ElementStream<ElementT> {
        val streamWithoutExcludedElements = stream.filterNot(predicate)

        return create(streamWithoutExcludedElements)
    }

    override fun distinct(): ElementStream<ElementT> {
        return create(stream.distinct())
    }

    override fun take(count: Integer32): ElementStream<ElementT> {
        if (count < Integer32.of(0)) {
            throw ArgumentNotValidException(Utf16String.of("count"), count,
                Utf16String.of("Count must be non-negative"))
        }

        return create(stream.take(count.unwrapInteger32()))
    }

    override fun takeWhile(predicate: Predicate<ElementT>): ElementStream<ElementT> {
        return create(stream.takeWhile(predicate))
    }

    override fun takeUntil(predicate: Predicate<ElementT>): ElementStream<ElementT> {
        val streamWithElementsUntilTrue = takeWhile { element -> !predicate(element) }

        return streamWithElementsUntilTrue
    }

    override fun drop(count: Integer32): ElementStream<ElementT> {
        if (count < Integer32.of(0)) {
            throw ArgumentNotValidException(Utf16String.of("count"), count,
                Utf16String.of("Count must be non-negative"))
        }

        return create(stream.drop(count.unwrapInteger32()))
    }

    override fun dropWhile(predicate: Predicate<ElementT>): ElementStream<ElementT> {
        return create(stream.dropWhile(predicate))
    }

    override fun dropUntil(predicate: Predicate<ElementT>): ElementStream<ElementT> {
        val streamWithoutDroppedElementsUntilTrue = dropWhile { element -> !predicate(element) }

        return streamWithoutDroppedElementsUntilTrue
    }

    override fun reverse(): ElementStream<ElementT> {
        val reversedStream = create(stream.reversed())

        return reversedStream
    }

    override fun shuffle(): ElementStream<ElementT> {
        val shuffledStream = create(stream.shuffled())

        return shuffledStream
    }

    override fun unwrapStream(): KCStream<ElementT> {
        return stream
    }

    override fun toFixedArray(): FixedArray<ElementT> {
        val count = Integer32.of(stream.count())
        val iterator: KCReadOnlyIterator<ElementT> = stream.iterator()

        return FixedArray(count) { iterator.next() }
    }

    override fun toArrayList(): ArrayList<ElementT> {
        val list: KCReadOnlyList<ElementT> = stream.toList()

        return ArrayList(list)
    }

    override fun toLinkedHashSet(): LinkedHashSet<ElementT> {
        val set: KCReadOnlySet<ElementT> = stream.toSet()

        return LinkedHashSet(set)
    }

    protected abstract fun createDerived(stream: ElementStream<ElementT>): ElementStream<ElementT>

    protected abstract fun <ElementT> create(stream: KCStream<ElementT>): ElementStream<ElementT>

    protected abstract fun <FirstT, SecondT> createPair(
        stream: KCStream<Pair<FirstT, SecondT>>
    ): PairStream<FirstT, SecondT>

    protected abstract fun <ElementT> createIterable(
        stream: KCStream<ReadOnlyIterable<ElementT>>
    ): IterableStream<ElementT>
}