@file:JvmName("ElementStreamUtility")

package io.mgfirefox.stream.element

import io.mgfirefox.data.pair.Pair
import io.mgfirefox.function.mapper.Mapper
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.JUSStream
import io.mgfirefox.stream.KCStream
import io.mgfirefox.stream.Stream
import io.mgfirefox.stream.convert.ConvertStream
import io.mgfirefox.stream.element.iterable.DefaultIterableStream
import io.mgfirefox.stream.element.iterable.IterableStream
import io.mgfirefox.stream.element.pair.DefaultPairStream
import io.mgfirefox.stream.element.pair.PairStream
import io.mgfirefox.stream.filter.FilterStream
import io.mgfirefox.stream.order.OrderStream
import io.mgfirefox.stream.transform.TransformStream

interface ElementStream<ElementT, out StreamT> : Stream<ElementT, StreamT>,
    TransformStream<ElementT, StreamT>, FilterStream<ElementT, StreamT>,
    OrderStream<ElementT, StreamT>, ConvertStream<ElementT, StreamT>
// @formatter:off
    where StreamT : ElementStream<ElementT, StreamT> { // @formatter:on
    override fun <ResultT> map(mapper: Mapper<ElementT, ResultT>): ElementStream<ResultT, *>
    override fun <ResultT, OtherT> mapToPair(
        mapper: Mapper<ElementT, Pair<ResultT, OtherT>>
    ): PairStream<ResultT, OtherT, *>

    override fun <ResultT, OtherT> mapToPair(
        mapper: Mapper<ElementT, ResultT>, otherMapper: Mapper<ElementT, OtherT>
    ): PairStream<ResultT, OtherT, *>

    override fun <ResultT> mapToIterable(
        mapper: Mapper<ElementT, ReadOnlyIterable<ResultT>>
    ): IterableStream<ResultT, *>

    override fun <OtherT> zip(other: Stream<OtherT, *>): PairStream<ElementT, OtherT, *>
}

fun <ElementT, StreamT> StreamT.toStream(): KCStream<ElementT>
// @formatter:off
    where StreamT : JUSElementStream<ElementT> { // @formatter:on
    return toList()
}

fun <ElementT, StreamT> StreamT.toJavaElementStream(): JUSElementStream<ElementT>
// @formatter:off
    where StreamT : KCStream<ElementT> { // @formatter:on
    return toList().stream()
}

fun <ElementT, StreamT> StreamT.wrapDefaultElementStream(): DefaultElementStream<ElementT>
// @formatter:off
    where StreamT : JUSElementStream<ElementT> { // @formatter:on
    return DefaultElementStream(toStream())
}

fun <FirstT, SecondT, StreamT> StreamT.wrapDefaultIterableStream(): DefaultPairStream<FirstT, SecondT>
// @formatter:off
    where StreamT : JUSElementStream<Pair<FirstT, SecondT>> { // @formatter:on
    return DefaultPairStream(toStream())
}

fun <ElementT, StreamT> StreamT.wrapDefaultIterableStream(): DefaultIterableStream<ElementT>
// @formatter:off
    where StreamT : JUSElementStream<ReadOnlyIterable<ElementT>> { // @formatter:on
    return DefaultIterableStream(toStream())
}

fun <ElementT, StreamT> StreamT.unwrapJavaStream(): JUSStream<ElementT, *>
// @formatter:off
    where StreamT : ElementStream<ElementT, *> { // @formatter:on
    return unwrapJavaElementStream()
}

fun <ElementT, StreamT> StreamT.unwrapJavaElementStream(): JUSElementStream<ElementT>
// @formatter:off
        where StreamT : ElementStream<ElementT, *> { // @formatter:on
    return unwrapStream().toJavaElementStream()
}