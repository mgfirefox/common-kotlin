package io.mgfirefox.data.array.number

import io.mgfirefox.data.array.`object`.Array
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer16
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.function.initializer.array.ArrayInitializer
import io.mgfirefox.function.initializer.array.unwrapArrayInitializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.accessor.index.indexes
import io.mgfirefox.utility.hash.HashCodeBuilder
import io.mgfirefox.utility.validation.validateIndex

class Integer16Array(private val integer16Array: KInteger16Array) : NumberArray,
    IndexAccessor<Integer16> {
    override val count: Integer32
        get() = Integer32.of(integer16Array.size)

    constructor(count: Integer32, initializer: ArrayInitializer<Integer16>) : this(
        KInteger16Array(count.unwrapInteger32()) { index ->
            initializer.unwrapArrayInitializer()(index).unwrapInteger16()
        })

    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is Integer16Array) {
            return Boolean.FALSE
        }

        if (!integer16Array.contentEquals(other.integer16Array)) {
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
        for (index in integer16Array.indices) {
            val index32 = Integer32.of(index)

            val integer16: Integer16 = this[index32]

            builder.add(integer16)
        }
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun get(index: Integer32): Integer16 {
        validateIndex(index, indexes)

        return Integer16.of(integer16Array[index.unwrapInteger32()])
    }

    override fun set(index: Integer32, element: Integer16) {
        validateIndex(index, indexes)

        integer16Array[index.unwrapInteger32()] = element.unwrapInteger16()
    }

    fun unwrapInteger16Array(): KInteger16Array {
        return integer16Array
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of(integer16Array.contentToString())

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    companion object {
        @JvmField
        val EMPTY: Integer16Array = Integer16Array(Integer32.U0) { Integer16.U0 }

        @JvmStatic
        fun of(vararg elements: Integer16): Integer16Array {
            return Integer16Array(
                Integer32.of(elements.size)) { index -> elements[index.unwrapInteger32()] }
        }

        @JvmStatic
        fun fromArray(array: Array<Integer16>): Integer16Array {
            return of(*array.unwrapArray())
        }
    }
}