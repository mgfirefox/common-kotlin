package io.mgfirefox.data.array.number

import io.mgfirefox.data.array.`object`.Array
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Float64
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

class Float64Array(private val float64Array: KFloat64Array) : NumberArray, IndexAccessor<Float64> {
    override val count: Integer32
        get() = Integer32.of(float64Array.size)

    constructor(count: Integer32, initializer: ArrayInitializer<Float64>) : this(
        KFloat64Array(count.unwrapInteger32()) { index ->
            initializer.unwrapArrayInitializer()(index).unwrapFloat64()
        })

    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is Float64Array) {
            return Boolean.FALSE
        }

        if (!float64Array.contentEquals(other.float64Array)) {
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
        for (index in float64Array.indices) {
            val index32 = Integer32.of(index)

            val float64: Float64 = this[index32]

            builder.add(float64)
        }
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun get(index: Integer32): Float64 {
        validateIndex(index, indexes)

        return Float64.of(float64Array[index.unwrapInteger32()])
    }

    override fun set(index: Integer32, element: Float64) {
        validateIndex(index, indexes)

        float64Array[index.unwrapInteger32()] = element.unwrapFloat64()
    }

    fun unwrapFloat64Array(): KFloat64Array {
        return float64Array
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of(float64Array.contentToString())

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    companion object {
        @JvmField
        val EMPTY: Float64Array = Float64Array(Integer32.U0) { Float64.U0D0 }

        @JvmStatic
        fun of(vararg elements: Float64): Float64Array {
            return Float64Array(
                Integer32.of(elements.size)) { index -> elements[index.unwrapInteger32()] }
        }

        @JvmStatic
        fun fromArray(array: Array<Float64>): Float64Array {
            return of(*array.unwrapArray())
        }
    }
}