package io.mgfirefox.stream.element.iterable

import io.mgfirefox.data.pair.Pair
import io.mgfirefox.function.mapper.Mapper
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.KCStream
import io.mgfirefox.stream.Stream
import io.mgfirefox.stream.element.DefaultElementStream
import io.mgfirefox.stream.element.JUSElementStream
import io.mgfirefox.stream.element.pair.DefaultPairStream

class DefaultIterableStream<ElementT>(iterableStream: KCStream<ReadOnlyIterable<ElementT>>) :
    AbstractIterableStream<ElementT, DefaultIterableStream<ElementT>>(iterableStream) {
    constructor(iterableStream: JUSElementStream<ReadOnlyIterable<ElementT>>) : this(
        iterableStream.toList())

    override fun <ResultT> map(
        mapper: Mapper<ReadOnlyIterable<ElementT>, ResultT>
    ): DefaultElementStream<ResultT> {
        return super.map(mapper) as DefaultElementStream<ResultT>
    }

    override fun <ResultT, OtherT> mapToPair(
        mapper: Mapper<ReadOnlyIterable<ElementT>, Pair<ResultT, OtherT>>
    ): DefaultPairStream<ResultT, OtherT> {
        return super.mapToPair(mapper) as DefaultPairStream<ResultT, OtherT>
    }

    override fun <ResultT, OtherT> mapToPair(
        mapper: Mapper<ReadOnlyIterable<ElementT>, ResultT>,
        otherMapper: Mapper<ReadOnlyIterable<ElementT>, OtherT>
    ): DefaultPairStream<ResultT, OtherT> {
        return super.mapToPair(mapper, otherMapper) as DefaultPairStream<ResultT, OtherT>
    }

    override fun <ResultT> mapToIterable(
        mapper: Mapper<ReadOnlyIterable<ElementT>, ReadOnlyIterable<ResultT>>
    ): DefaultIterableStream<ResultT> {
        return super.mapToIterable(mapper) as DefaultIterableStream<ResultT>
    }

    override fun <OtherT> zip(
        other: Stream<OtherT, *>
    ): DefaultPairStream<ReadOnlyIterable<ElementT>, OtherT> {
        return super.zip(other) as DefaultPairStream<ReadOnlyIterable<ElementT>, OtherT>
    }

    override fun createDerived(
        stream: KCStream<ReadOnlyIterable<ElementT>>
    ): DefaultIterableStream<ElementT> {
        return createIterable(stream)
    }

    override fun <ElementT> create(stream: KCStream<ElementT>): DefaultElementStream<ElementT> {
        return DefaultElementStream(stream)
    }

    override fun <FirstT, SecondT> createPair(
        stream: KCStream<Pair<FirstT, SecondT>>
    ): DefaultPairStream<FirstT, SecondT> {
        return DefaultPairStream(stream)
    }

    override fun <ElementT> createIterable(
        stream: KCStream<ReadOnlyIterable<ElementT>>
    ): DefaultIterableStream<ElementT> {
        return DefaultIterableStream(stream)
    }

    companion object {
        @JvmStatic
        fun <ElementT> fromIterable(
            iterable: ReadOnlyIterable<ReadOnlyIterable<ElementT>>
        ): DefaultIterableStream<ElementT> {
            return DefaultIterableStream(iterable)
        }
    }
}