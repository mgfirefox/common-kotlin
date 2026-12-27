package io.mgfirefox.data.array.`object`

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
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.character.utf.Utf16Character
import io.mgfirefox.data.character.utf.Utf32Character
import io.mgfirefox.data.number.Float32
import io.mgfirefox.data.number.Float64
import io.mgfirefox.data.number.Integer16
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.Integer64
import io.mgfirefox.data.number.Integer8
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.function.initializer.array.ArrayInitializer
import io.mgfirefox.function.initializer.array.unwrapArrayInitializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.accessor.index.indexes
import io.mgfirefox.`object`.convertible.string.utf.Utf16StringConvertible
import io.mgfirefox.`object`.countable.Countable
import io.mgfirefox.`object`.equatable.Equatable
import io.mgfirefox.utility.hash.HashCodeBuilder
import io.mgfirefox.utility.validation.validateIndex

class Array<ElementT>(private val array: KArray<ElementT>) : Countable, Equatable,
    IndexAccessor<ElementT>, Utf16StringConvertible {
    override val count: Integer32
        get() = Integer32.of(array.size)

    constructor(count: Integer32, initializer: ArrayInitializer<ElementT>) : this(
        KArray(count.unwrapInteger32(), initializer.unwrapArrayInitializer()))

    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is Array<ElementT>) {
            return Boolean.FALSE
        }

        if (!array.contentEquals(other.array)) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    override fun equals(other: Any?): KBoolean {
        return isEqualTo(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        val builder = HashCodeBuilder()

        buildHashCode(builder)

        val hashCode = builder.build()

        return hashCode
    }

    private fun buildHashCode(builder: HashCodeBuilder) {
        for (index in array.indices) {
            val index32 = Integer32.of(index)

            val element: ElementT = this[index32]

            builder.add(element)
        }
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun get(index: Integer32): ElementT {
        validateIndex(index, indexes)

        return array[index.unwrapInteger32()]
    }

    override fun set(index: Integer32, element: ElementT) {
        validateIndex(index, indexes)

        array[index.unwrapInteger32()] = element
    }

    fun unwrapArray(): KArray<ElementT> {
        return array
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of(array.contentToString())

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    companion object {
        private val EMPTY: Array<Any?> = Array(Integer32.U0) { null }

        @JvmStatic
        fun <ElementT> of(vararg elements: ElementT): Array<ElementT> {
            return Array(Integer32.of(elements.size)) { index -> elements[index.unwrapInteger32()] }
        }

        @JvmStatic
        fun <ElementT> ofEmpty(): Array<ElementT> {
            @Suppress("UNCHECKED_CAST") return EMPTY as Array<ElementT>
        }

        @JvmStatic
        fun <ElementT> ofNulls(count: Integer32): Array<ElementT?> {
            return Array(count) { null }
        }

        @JvmStatic
        fun fromInteger8Array(integer8Array: Integer8Array): Array<Integer8> {
            return Array(integer8Array.count) { index -> integer8Array[index] }
        }

        @JvmStatic
        fun fromInteger16Array(integer16Array: Integer16Array): Array<Integer16> {
            return Array(integer16Array.count) { index -> integer16Array[index] }
        }

        @JvmStatic
        fun fromInteger32Array(integer32Array: Integer32Array): Array<Integer32> {
            return Array(integer32Array.count) { index -> integer32Array[index] }
        }

        @JvmStatic
        fun fromInteger64Array(integer64Array: Integer64Array): Array<Integer64> {
            return Array(integer64Array.count) { index -> integer64Array[index] }
        }

        @JvmStatic
        fun fromFloat32Array(float32Array: Float32Array): Array<Float32> {
            return Array(float32Array.count) { index -> float32Array[index] }
        }

        @JvmStatic
        fun fromFloat64Array(float64Array: Float64Array): Array<Float64> {
            return Array(float64Array.count) { index -> float64Array[index] }
        }

        @JvmStatic
        fun fromBooleanArray(booleanArray: BooleanArray): Array<Boolean> {
            return Array(booleanArray.count) { index -> booleanArray[index] }
        }

        @JvmStatic
        fun fromUtf16CharacterArray(
            utf16CharacterArray: Utf16CharacterArray
        ): Array<Utf16Character> {
            return Array(utf16CharacterArray.count) { index -> utf16CharacterArray[index] }
        }

        @JvmStatic
        fun fromUtf32CharacterArray(
            utf32CharacterArray: Utf32CharacterArray
        ): Array<Utf32Character> {
            return Array(utf32CharacterArray.count) { index -> utf32CharacterArray[index] }
        }
    }
}