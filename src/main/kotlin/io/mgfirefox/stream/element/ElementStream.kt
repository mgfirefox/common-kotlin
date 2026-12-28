package io.mgfirefox.stream.element

import io.mgfirefox.data.pair.Pair
import io.mgfirefox.function.mapper.Mapper
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.Stream
import io.mgfirefox.stream.convert.ConvertStream
import io.mgfirefox.stream.element.iterable.IterableStream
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

    fun unwrapJavaElementStream(): JUSElementStream<ElementT>
}