@file:JvmName("ConvertStreamUtility")

package io.mgfirefox.stream.convert

import io.mgfirefox.collection.array.FixedArray
import io.mgfirefox.collection.list.ArrayList
import io.mgfirefox.collection.set.LinkedHashSet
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
import io.mgfirefox.stream.Stream

interface ConvertStream<ElementT, out StreamT> : Stream<ElementT, StreamT>
// @formatter:off
    where StreamT : ConvertStream<ElementT, StreamT> { // @formatter:on
    fun toArray(): Array<ElementT>

    fun toFixedArray(): FixedArray<ElementT>

    fun toArrayList(): ArrayList<ElementT>

    fun toLinkedHashSet(): LinkedHashSet<ElementT>
}

fun ConvertStream<Integer8, *>.toInteger8Array(): Integer8Array {
    val array = toArray()

    return Integer8Array.fromArray(array)
}

fun ConvertStream<Integer16, *>.toInteger16Array(): Integer16Array {
    val array = toArray()

    return Integer16Array.fromArray(array)
}

fun ConvertStream<Integer32, *>.toInteger32Array(): Integer32Array {
    val array = toArray()

    return Integer32Array.fromArray(array)
}

fun ConvertStream<Integer64, *>.toInteger64Array(): Integer64Array {
    val array = toArray()

    return Integer64Array.fromArray(array)
}

fun ConvertStream<Float32, *>.toFloat32Array(): Float32Array {
    val array = toArray()

    return Float32Array.fromArray(array)
}

fun ConvertStream<Float64, *>.toFloat64Array(): Float64Array {
    val array = toArray()

    return Float64Array.fromArray(array)
}

fun ConvertStream<Boolean, *>.toBooleanArray(): BooleanArray {
    val array = toArray()

    return BooleanArray.fromArray(array)
}

fun ConvertStream<Utf16Character, *>.toUtf16CharacterArray(): Utf16CharacterArray {
    val array = toArray()

    return Utf16CharacterArray.fromArray(array)
}

fun ConvertStream<Utf32Character, *>.toUtf32CharacterArray(): Utf32CharacterArray {
    val array = toArray()

    return Utf32CharacterArray.fromArray(array)
}