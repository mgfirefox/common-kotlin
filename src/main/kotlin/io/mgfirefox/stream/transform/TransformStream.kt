package io.mgfirefox.stream.transform

import io.mgfirefox.data.pair.Pair
import io.mgfirefox.function.mapper.Mapper
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.Stream
import io.mgfirefox.stream.transform.comparable.ComparableTransformStream
import io.mgfirefox.stream.transform.element.ElementTransformStream
import io.mgfirefox.stream.transform.iterable.IterableTransformStream
import io.mgfirefox.stream.transform.pair.PairTransformStream

interface TransformStream<out ElementT, out StreamT> : Stream<ElementT, StreamT>
// @formatter:off
    where StreamT : TransformStream<ElementT, StreamT> { // @formatter:on
    fun <ResultT> map(mapper: Mapper<ElementT, ResultT>): ElementTransformStream<ResultT, *>
    fun <ResultT, OtherT> mapToPair(
        mapper: Mapper<ElementT, Pair<ResultT, OtherT>>
    ): PairTransformStream<ResultT, OtherT, *>
    // @formatter:off
    fun <ResultT, OtherT> mapToPair(
        mapper: Mapper<ElementT, ResultT>, otherMapper: Mapper<ElementT, OtherT>
    ): PairTransformStream<ResultT, OtherT, *>
    fun <ResultT> mapToIterable(
        mapper: Mapper<ElementT, ReadOnlyIterable<ResultT>>
    ): IterableTransformStream<ResultT, *>
    fun <ComparableT> mapToComparable(
        mapper: Mapper<ElementT, ComparableT>
    ): ComparableTransformStream<ComparableT, *>
    // @formatter:off
        where ComparableT : Comparable<ComparableT> // @formatter:on // @formatter:on

    fun <OtherT> zip(other: Stream<OtherT, *>): PairTransformStream<ElementT, OtherT, *>
}