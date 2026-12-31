package io.mgfirefox.stream.generic.element

import io.mgfirefox.data.array.bool.BooleanArray
import io.mgfirefox.data.array.character.utf.Utf16CharacterArray
import io.mgfirefox.data.array.character.utf.Utf32CharacterArray
import io.mgfirefox.data.array.generic.Array
import io.mgfirefox.data.array.number.Float32Array
import io.mgfirefox.data.array.number.Float64Array
import io.mgfirefox.data.array.number.Integer16Array
import io.mgfirefox.data.array.number.Integer32Array
import io.mgfirefox.data.array.number.Integer64Array
import io.mgfirefox.data.array.number.Integer8Array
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
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.KSStream
import io.mgfirefox.stream.generic.comparable.ComparableStream
import io.mgfirefox.stream.generic.comparable.DefaultComparableStream
import io.mgfirefox.stream.generic.iterable.DefaultIterableStream
import io.mgfirefox.stream.generic.iterable.IterableStream
import io.mgfirefox.stream.generic.pair.DefaultPairStream
import io.mgfirefox.stream.generic.pair.PairStream

class DefaultElementStream<ElementT>(elementStream: KSStream<ElementT>) :
    AbstractElementStream<ElementT>(elementStream) {
    override fun createDerivedStream(stream: KSStream<ElementT>): ElementStream<ElementT> {
        return createElementStream(stream)
    }

    override fun <ElementT> createElementStream(
        elementStream: KSStream<ElementT>
    ): ElementStream<ElementT> {
        return DefaultElementStream(elementStream)
    }

    override fun <FirstT, SecondT> createPairStream(
        pairStream: KSStream<Pair<FirstT, SecondT>>
    ): PairStream<FirstT, SecondT> {
        return DefaultPairStream(pairStream)
    }

    override fun <ElementT> createIterableStream(
        iterableStream: KSStream<ReadOnlyIterable<ElementT>>
    ): IterableStream<ElementT> {
        return DefaultIterableStream(iterableStream)
    }

    override fun <ComparableT> createComparableStream(
        comparableStream: KSStream<ComparableT>
    ): ComparableStream<ComparableT>
    // @formatter:off
        where ComparableT : Comparable<ComparableT> { // @formatter:on
        return DefaultComparableStream(comparableStream)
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
            return DefaultElementStream(array.unwrapArray().asSequence())
        }

        @JvmStatic
        fun <ElementT> fromIterable(
            iterable: ReadOnlyIterable<ElementT>
        ): DefaultElementStream<ElementT> {
            return DefaultElementStream(iterable.unwrapReadOnlyIterable().asSequence())
        }
    }
}