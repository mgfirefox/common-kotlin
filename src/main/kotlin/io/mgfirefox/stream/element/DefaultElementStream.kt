package io.mgfirefox.stream.element

import io.mgfirefox.data.array.bool.BooleanArray
import io.mgfirefox.data.array.character.utf.Utf16CharacterArray
import io.mgfirefox.data.array.character.utf.Utf32CharacterArray
import io.mgfirefox.data.array.number.Float32Array
import io.mgfirefox.data.array.number.Float64Array
import io.mgfirefox.data.array.number.Integer16Array
import io.mgfirefox.data.array.number.Integer32Array
import io.mgfirefox.data.array.number.Integer64Array
import io.mgfirefox.data.array.number.Integer8Array
import io.mgfirefox.data.array.`object`.Array
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.character.utf.Utf16Character
import io.mgfirefox.data.character.utf.Utf32Character
import io.mgfirefox.data.number.Float32
import io.mgfirefox.data.number.Float64
import io.mgfirefox.data.number.Integer16
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.Integer64
import io.mgfirefox.data.number.Integer8
import io.mgfirefox.data.pair.Pair
import io.mgfirefox.function.mapper.Mapper
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.KCStream
import io.mgfirefox.stream.Stream
import io.mgfirefox.stream.element.iterable.DefaultIterableStream
import io.mgfirefox.stream.element.pair.DefaultPairStream

class DefaultElementStream<ElementT>(elementStream: KCStream<ElementT>) :
    AbstractElementStream<ElementT, DefaultElementStream<ElementT>>(elementStream) {
    constructor(elementStream: JUSElementStream<ElementT>) : this(elementStream.toList())

    override fun <ResultT> map(
        mapper: Mapper<ElementT, ResultT>
    ): DefaultElementStream<ResultT> {
        return super.map(mapper) as DefaultElementStream<ResultT>
    }

    override fun <ResultT, OtherT> mapToPair(
        mapper: Mapper<ElementT, Pair<ResultT, OtherT>>
    ): DefaultPairStream<ResultT, OtherT> {
        return super.mapToPair(mapper) as DefaultPairStream<ResultT, OtherT>
    }

    override fun <ResultT, OtherT> mapToPair(
        mapper: Mapper<ElementT, ResultT>, otherMapper: Mapper<ElementT, OtherT>
    ): DefaultPairStream<ResultT, OtherT> {
        return super.mapToPair(mapper, otherMapper) as DefaultPairStream<ResultT, OtherT>
    }

    override fun <ResultT> mapToIterable(
        mapper: Mapper<ElementT, ReadOnlyIterable<ResultT>>
    ): DefaultIterableStream<ResultT> {
        return super.mapToIterable(mapper) as DefaultIterableStream<ResultT>
    }

    override fun <OtherT> zip(
        other: Stream<OtherT, *>
    ): DefaultPairStream<ElementT, OtherT> {
        return super.zip(other) as DefaultPairStream<ElementT, OtherT>
    }

    override fun createDerived(stream: KCStream<ElementT>): DefaultElementStream<ElementT> {
        return create(stream)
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
        fun fromInteger8Array(integer8Array: Integer8Array): DefaultElementStream<Integer8> {
            val array = Array.fromInteger8Array(integer8Array)

            return fromArray(array)
        }

        @JvmStatic
        fun fromInteger16Array(integer16Array: Integer16Array): DefaultElementStream<Integer16> {
            val array = Array.fromInteger16Array(integer16Array)

            return fromArray(array)
        }

        @JvmStatic
        fun fromInteger32Array(integer32Array: Integer32Array): DefaultElementStream<Integer32> {
            val array = Array.fromInteger32Array(integer32Array)

            return fromArray(array)
        }

        @JvmStatic
        fun fromInteger64Array(integer64Array: Integer64Array): DefaultElementStream<Integer64> {
            val array = Array.fromInteger64Array(integer64Array)

            return fromArray(array)
        }

        @JvmStatic
        fun fromFloat32Array(float32Array: Float32Array): DefaultElementStream<Float32> {
            val array = Array.fromFloat32Array(float32Array)

            return fromArray(array)
        }

        @JvmStatic
        fun fromFloat64Array(float64Array: Float64Array): DefaultElementStream<Float64> {
            val array = Array.fromFloat64Array(float64Array)

            return fromArray(array)
        }

        @JvmStatic
        fun fromBooleanArray(booleanArray: BooleanArray): DefaultElementStream<Boolean> {
            val array = Array.fromBooleanArray(booleanArray)

            return fromArray(array)
        }

        @JvmStatic
        fun fromUtf16CharacterArray(
            utf16CharacterArray: Utf16CharacterArray
        ): DefaultElementStream<Utf16Character> {
            val array = Array.fromUtf16CharacterArray(utf16CharacterArray)

            return fromArray(array)
        }

        @JvmStatic
        fun fromUtf32CharacterArray(
            utf32CharacterArray: Utf32CharacterArray
        ): DefaultElementStream<Utf32Character> {
            val array = Array.fromUtf32CharacterArray(utf32CharacterArray)

            return fromArray(array)
        }

        @JvmStatic
        fun <ElementT> fromArray(array: Array<ElementT>): DefaultElementStream<ElementT> {
            return DefaultElementStream(array.unwrapArray().toList())
        }

        @JvmStatic
        fun <ElementT> fromIterable(
            iterable: ReadOnlyIterable<ElementT>
        ): DefaultElementStream<ElementT> {
            return DefaultElementStream(iterable)
        }
    }
}