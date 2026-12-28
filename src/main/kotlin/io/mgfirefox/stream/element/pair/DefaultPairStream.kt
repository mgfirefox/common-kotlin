package io.mgfirefox.stream.element.pair

import io.mgfirefox.data.pair.Pair
import io.mgfirefox.function.mapper.Mapper
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.KCStream
import io.mgfirefox.stream.Stream
import io.mgfirefox.stream.element.DefaultElementStream
import io.mgfirefox.stream.element.JUSElementStream
import io.mgfirefox.stream.element.iterable.DefaultIterableStream

class DefaultPairStream<FirstT, SecondT>(pairStream: KCStream<Pair<FirstT, SecondT>>) :
    AbstractPairStream<FirstT, SecondT, DefaultPairStream<FirstT, SecondT>>(pairStream) {
    constructor(pairStream: JUSElementStream<Pair<FirstT, SecondT>>) : this(pairStream.toList())

    override fun <ResultT> map(
        mapper: Mapper<Pair<FirstT, SecondT>, ResultT>
    ): DefaultElementStream<ResultT> {
        return super.map(mapper) as DefaultElementStream<ResultT>
    }

    override fun <ResultT, OtherT> mapToPair(
        mapper: Mapper<Pair<FirstT, SecondT>, Pair<ResultT, OtherT>>
    ): DefaultPairStream<ResultT, OtherT> {
        return super.mapToPair(mapper) as DefaultPairStream<ResultT, OtherT>
    }

    override fun <ResultT, OtherT> mapToPair(
        mapper: Mapper<Pair<FirstT, SecondT>, ResultT>,
        otherMapper: Mapper<Pair<FirstT, SecondT>, OtherT>
    ): DefaultPairStream<ResultT, OtherT> {
        return super.mapToPair(mapper, otherMapper) as DefaultPairStream<ResultT, OtherT>
    }

    override fun <ResultT> mapToIterable(
        mapper: Mapper<Pair<FirstT, SecondT>, ReadOnlyIterable<ResultT>>
    ): DefaultIterableStream<ResultT> {
        return super.mapToIterable(mapper) as DefaultIterableStream<ResultT>
    }

    override fun <OtherT> zip(
        other: Stream<OtherT, *>
    ): DefaultPairStream<Pair<FirstT, SecondT>, OtherT> {
        return super.zip(other) as DefaultPairStream<Pair<FirstT, SecondT>, OtherT>
    }

    override fun createDerived(
        stream: KCStream<Pair<FirstT, SecondT>>
    ): DefaultPairStream<FirstT, SecondT> {
        return createPair(stream)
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
        fun <FirstT, SecondT> fromIterable(
            iterable: ReadOnlyIterable<Pair<FirstT, SecondT>>
        ): DefaultPairStream<FirstT, SecondT> {
            return DefaultPairStream(iterable)
        }
    }
}