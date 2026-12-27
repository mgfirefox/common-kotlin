package io.mgfirefox.data.array.number

import io.mgfirefox.data.array.`object`.Array
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.Integer64
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.function.initializer.array.ArrayInitializer
import io.mgfirefox.function.initializer.array.unwrapArrayInitializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.accessor.index.indexes
import io.mgfirefox.utility.hash.HashCodeBuilder
import io.mgfirefox.utility.validation.validateIndex

class Integer64Array(private val integer64Array: KInteger64Array) : NumberArray,
    IndexAccessor<Integer64> {
    override val count: Integer32
        get() = Integer32.of(integer64Array.size)

    constructor(count: Integer32, initializer: ArrayInitializer<Integer64>) : this(
        KInteger64Array(count.unwrapInteger32()) { index ->
            initializer.unwrapArrayInitializer()(index).unwrapInteger64()
        })

    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is Integer64Array) {
            return Boolean.FALSE
        }

        if (!integer64Array.contentEquals(other.integer64Array)) {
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
        for (index in integer64Array.indices) {
            val index32 = Integer32.of(index)

            val integer64: Integer64 = this[index32]

            builder.add(integer64)
        }
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun get(index: Integer32): Integer64 {
        validateIndex(index, indexes)

        return Integer64.of(integer64Array[index.unwrapInteger32()])
    }

    override fun set(index: Integer32, element: Integer64) {
        validateIndex(index, indexes)

        integer64Array[index.unwrapInteger32()] = element.unwrapInteger64()
    }

    fun unwrapInteger64Array(): KInteger64Array {
        return integer64Array
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of(integer64Array.contentToString())

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    companion object {
        @JvmField
        val EMPTY: Integer64Array = Integer64Array(Integer32.U0) { Integer64.U0 }

        @JvmStatic
        fun of(vararg elements: Integer64): Integer64Array {
            return Integer64Array(
                Integer32.of(elements.size)) { index -> elements[index.unwrapInteger32()] }
        }

        @JvmStatic
        fun fromArray(array: Array<Integer64>): Integer64Array {
            return of(*array.unwrapArray())
        }
    }
}