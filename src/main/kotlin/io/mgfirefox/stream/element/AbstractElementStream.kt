package io.mgfirefox.stream.element

import io.mgfirefox.collection.array.FixedArray
import io.mgfirefox.collection.list.ArrayList
import io.mgfirefox.collection.list.KCReadOnlyList
import io.mgfirefox.collection.set.KCReadOnlySet
import io.mgfirefox.collection.set.LinkedHashSet
import io.mgfirefox.data.array.`object`.Array
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.pair.Pair
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.argument.ArgumentNotValidException
import io.mgfirefox.function.mapper.Mapper
import io.mgfirefox.function.predicate.Predicate
import io.mgfirefox.function.predicate.unwrapPredicate
import io.mgfirefox.iterator.collection.ElementReadOnlyIterator
import io.mgfirefox.iterator.collection.ReadOnlyCollectionIterator
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.JUSStream
import io.mgfirefox.stream.KCStream
import io.mgfirefox.stream.Stream
import io.mgfirefox.stream.element.iterable.IterableStream
import io.mgfirefox.stream.element.pair.PairStream

abstract class AbstractElementStream<ElementT> protected constructor(
    private val elementStream: KCStream<ElementT>
) : ElementStream<ElementT> {
    protected constructor(elementStream: JUSElementStream<ElementT>) : this(elementStream.toList())

    override fun <ResultT> map(mapper: Mapper<ElementT, ResultT>): ElementStream<ResultT> {
        return create(mapStream(mapper))
    }

    override fun <FirstT, SecondT> mapToPair(
        mapper: Mapper<ElementT, Pair<FirstT, SecondT>>
    ): PairStream<FirstT, SecondT> {
        return createPair(elementStream.map(mapper))
    }

    override fun <FirstT, SecondT> mapToPair(
        firstMapper: Mapper<ElementT, FirstT>, secondMapper: Mapper<ElementT, SecondT>
    ): PairStream<FirstT, SecondT> {
        return mapToPair { element -> Pair(firstMapper(element), secondMapper(element)) }
    }

    override fun <ResultT> mapToIterable(
        mapper: Mapper<ElementT, ReadOnlyIterable<ResultT>>
    ): IterableStream<ResultT> {
        return createIterable(elementStream.map(mapper))
    }

    override fun <OtherT> zip(other: Stream<OtherT>): PairStream<ElementT, OtherT> {
        val zippedStream =
            create(elementStream.zip(other.unwrapStream())).mapToPair { pair -> Pair(pair) }

        return zippedStream
    }

    override fun filter(predicate: Predicate<ElementT>): ElementStream<ElementT> {
        return create(elementStream.filter(predicate.unwrapPredicate()))
    }

    override fun exclude(predicate: Predicate<ElementT>): ElementStream<ElementT> {
        val streamWithoutExcludedElements = elementStream.filterNot(predicate.unwrapPredicate())

        return create(streamWithoutExcludedElements)
    }

    override fun distinct(): ElementStream<ElementT> {
        return create(elementStream.distinct())
    }

    override fun take(count: Integer32): ElementStream<ElementT> {
        validateCountNonNegative(count)

        return create(elementStream.take(count.unwrapInteger32()))
    }

    override fun takeWhile(predicate: Predicate<ElementT>): ElementStream<ElementT> {
        return create(elementStream.takeWhile(predicate.unwrapPredicate()))
    }

    override fun takeUntil(predicate: Predicate<ElementT>): ElementStream<ElementT> {
        val streamWithElementsUntilTrue = takeWhile { element -> !predicate(element) }

        return streamWithElementsUntilTrue
    }

    override fun drop(count: Integer32): ElementStream<ElementT> {
        validateCountNonNegative(count)

        return create(elementStream.drop(count.unwrapInteger32()))
    }

    override fun dropWhile(predicate: Predicate<ElementT>): ElementStream<ElementT> {
        return create(elementStream.dropWhile(predicate.unwrapPredicate()))
    }

    override fun dropUntil(predicate: Predicate<ElementT>): ElementStream<ElementT> {
        val streamWithoutDroppedElementsUntilTrue = dropWhile { element -> !predicate(element) }

        return streamWithoutDroppedElementsUntilTrue
    }

    override fun reverse(): ElementStream<ElementT> {
        val reversedStream = create(elementStream.reversed())

        return reversedStream
    }

    override fun shuffle(): ElementStream<ElementT> {
        val shuffledStream = create(elementStream.shuffled())

        return shuffledStream
    }

    override fun unwrapStream(): KCStream<ElementT> {
        return elementStream
    }

    override fun unwrapJavaStream(): JUSStream<ElementT, *> {
        return unwrapJavaElementStream()
    }

    override fun unwrapJavaElementStream(): JUSElementStream<ElementT> {
        return elementStream.toList().stream()
    }

    override fun toArray(): Array<ElementT> {
        val count = Integer32.of(elementStream.count())
        val iterator: ReadOnlyCollectionIterator<ElementT> =
            ElementReadOnlyIterator(elementStream.iterator())

        return Array(count) { iterator.getNext() }
    }

    override fun toFixedArray(): FixedArray<ElementT> {
        val count = Integer32.of(elementStream.count())
        val iterator: ReadOnlyCollectionIterator<ElementT> =
            ElementReadOnlyIterator(elementStream.iterator())

        return FixedArray(count) { iterator.getNext() }
    }

    override fun toArrayList(): ArrayList<ElementT> {
        val list: KCReadOnlyList<ElementT> = elementStream.toList()

        return ArrayList(list)
    }

    override fun toLinkedHashSet(): LinkedHashSet<ElementT> {
        val set: KCReadOnlySet<ElementT> = elementStream.toSet()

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

    protected fun validateCountNonNegative(count: Integer32) {
        if (count >= Integer32.of(0)) {
            return
        }

        throw ArgumentNotValidException(Utf16String.of("count"), count,
            Utf16String.of("count must be non-negative"))
    }

    private fun <ResultT> mapStream(mapper: Mapper<ElementT, ResultT>): KCStream<ResultT> {
        val mappedStream = elementStream.map(mapper)

        return mappedStream
    }
}