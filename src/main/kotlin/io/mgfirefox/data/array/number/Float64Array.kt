package io.mgfirefox.data.array.number

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Float64
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.Initializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.container.Container

class Float64Array(private val float64Array: KFloat64Array) : NumberArray, IndexAccessor<Float64>,
    Container<Float64> {
    override val count: Integer32
        get() = Integer32.of(float64Array.size)

    constructor(count: Integer32, initializer: Initializer<Float64>) : this(
        KFloat64Array(count.unwrapInteger32()) { index ->
            initializer(Integer32.of(index)).unwrapFloat64()
        })

    override fun isEqual(other: Any?): Boolean {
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
        return isEqual(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        return Integer32.of(float64Array.contentHashCode())
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun get(index: Integer32): Float64 {
        if (!isIndexValid(index) == Boolean.TRUE) {
            throw IndexNotValidException(index, count)
        }

        return Float64.of(float64Array[index.unwrapInteger32()])
    }

    override fun set(index: Integer32, element: Float64) {
        if (!isIndexValid(index) == Boolean.TRUE) {
            throw IndexNotValidException(index, count)
        }

        float64Array[index.unwrapInteger32()] = element.unwrapFloat64()
    }

    override fun isContaining(element: Float64): Boolean {
        return Boolean.of(float64Array.any { it == element.unwrapFloat64() })
    }

    private fun isIndexValid(index: Integer32): Boolean {
        return Boolean.of(index.unwrapInteger32() in float64Array.indices)
    }

    fun unwrapFloat64Array(): KFloat64Array {
        return float64Array
    }

    override fun toUtf16String(): Utf16String {
        return Utf16String.of(float64Array.contentToString())
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    companion object {
        @JvmStatic
        fun of(vararg elements: Float64): Float64Array {
            return Float64Array(
                Integer32.of(elements.size)) { index -> elements[index.unwrapInteger32()] }
        }
    }
}