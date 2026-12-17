@file:JvmName("ElementStreamUtility")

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
import io.mgfirefox.function.predicate.Predicate
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.Stream
import io.mgfirefox.stream.convert.ConvertStream
import io.mgfirefox.stream.element.iterable.IterableStream
import io.mgfirefox.stream.element.pair.PairStream
import io.mgfirefox.stream.filter.FilterStream
import io.mgfirefox.stream.order.OrderStream
import io.mgfirefox.stream.transform.TransformStream

interface ElementStream<ElementT> : Stream<ElementT>, TransformStream<ElementT>,
    FilterStream<ElementT>, OrderStream<ElementT>, ConvertStream<ElementT> {
    override fun <ResultT> map(mapper: Mapper<ElementT, ResultT>): ElementStream<ResultT>
    override fun <FirstT, SecondT> mapToPair(
        mapper: Mapper<ElementT, Pair<FirstT, SecondT>>
    ): PairStream<FirstT, SecondT>

    override fun <FirstT, SecondT> mapToPair(
        firstMapper: Mapper<ElementT, FirstT>, secondMapper: Mapper<ElementT, SecondT>
    ): PairStream<FirstT, SecondT>

    override fun <ResultT> mapToIterable(
        mapper: Mapper<ElementT, ReadOnlyIterable<ResultT>>
    ): IterableStream<ResultT>

    override fun <OtherT> zip(other: Stream<OtherT>): PairStream<ElementT, OtherT>

    override fun filter(predicate: Predicate<ElementT>): ElementStream<ElementT>
    override fun exclude(predicate: Predicate<ElementT>): ElementStream<ElementT>
    override fun distinct(): ElementStream<ElementT>

    override fun take(count: Integer32): ElementStream<ElementT>
    override fun takeWhile(predicate: Predicate<ElementT>): ElementStream<ElementT>
    override fun takeUntil(predicate: Predicate<ElementT>): ElementStream<ElementT>

    override fun drop(count: Integer32): ElementStream<ElementT>
    override fun dropWhile(predicate: Predicate<ElementT>): ElementStream<ElementT>
    override fun dropUntil(predicate: Predicate<ElementT>): ElementStream<ElementT>

    override fun reverse(): ElementStream<ElementT>

    override fun shuffle(): ElementStream<ElementT>

    fun unwrapJavaElementStream(): JUSElementStream<ElementT>
}

fun ElementStream<Integer8>.toInteger8Array(): Integer8Array {
    val array = toArray()

    return Integer8Array.fromArray(array)
}

fun ElementStream<Integer16>.toInteger16Array(): Integer16Array {
    val array = toArray()

    return Integer16Array.fromArray(array)
}

fun ElementStream<Integer32>.toInteger32Array(): Integer32Array {
    val array = toArray()

    return Integer32Array.fromArray(array)
}

fun ElementStream<Integer64>.toInteger64Array(): Integer64Array {
    val array = toArray()

    return Integer64Array.fromArray(array)
}

fun ElementStream<Float32>.toFloat32Array(): Float32Array {
    val array = toArray()

    return Float32Array.fromArray(array)
}

fun ElementStream<Float64>.toFloat64Array(): Float64Array {
    val array = toArray()

    return Float64Array.fromArray(array)
}

fun ElementStream<Boolean>.toBooleanArray(): BooleanArray {
    val array = toArray()

    return BooleanArray.fromArray(array)
}

fun ElementStream<Utf16Character>.toUtf16CharacterArray(): Utf16CharacterArray {
    val array = toArray()

    return Utf16CharacterArray.fromArray(array)
}

fun ElementStream<Utf32Character>.toUtf32CharacterArray(): Utf32CharacterArray {
    val array = toArray()

    return Utf32CharacterArray.fromArray(array)
}