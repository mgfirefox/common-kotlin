package io.mgfirefox.data.array.number

import io.mgfirefox.data.array.`object`.Array
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.Integer8
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.function.initializer.array.ArrayInitializer
import io.mgfirefox.function.initializer.array.unwrapArrayInitializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.accessor.index.indexes
import io.mgfirefox.utility.hash.HashCodeBuilder
import io.mgfirefox.utility.validation.validateIndex

class Integer8Array(private val integer8Array: KInteger8Array) : NumberArray,
    IndexAccessor<Integer8> {
    override val count: Integer32
        get() = Integer32.of(integer8Array.size)

    constructor(count: Integer32, initializer: ArrayInitializer<Integer8>) : this(
        KInteger8Array(count.unwrapInteger32()) { index ->
            initializer.unwrapArrayInitializer()(index).unwrapInteger8()
        })

    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is Integer8Array) {
            return Boolean.FALSE
        }

        if (!integer8Array.contentEquals(other.integer8Array)) {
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
        for (index in integer8Array.indices) {
            val index32 = Integer32.of(index)

            val integer8: Integer8 = this[index32]

            builder.add(integer8)
        }
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun get(index: Integer32): Integer8 {
        validateIndex(index, indexes)

        return Integer8.of(integer8Array[index.unwrapInteger32()])
    }

    override fun set(index: Integer32, element: Integer8) {
        validateIndex(index, indexes)

        integer8Array[index.unwrapInteger32()] = element.unwrapInteger8()
    }

    fun unwrapInteger8Array(): KInteger8Array {
        return integer8Array
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of(integer8Array.contentToString())

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    companion object {
        @JvmField
        val EMPTY: Integer8Array = Integer8Array(Integer32.U0) { Integer8.U0 }

        @JvmStatic
        fun of(vararg elements: Integer8): Integer8Array {
            return Integer8Array(
                Integer32.of(elements.size)) { index -> elements[index.unwrapInteger32()] }
        }

        @JvmStatic
        fun fromArray(array: Array<Integer8>): Integer8Array {
            return of(*array.unwrapArray())
        }
    }
}