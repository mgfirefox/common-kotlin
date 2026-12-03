package io.mgfirefox.data.array.number

import io.mgfirefox.data.number.Float64
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.Initializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.container.Container

class Float64Array(private val float64Array: KFloat64Array) : NumberArray, IndexAccessor<Float64>,
    Container<Float64> {
    override val count: Int
        get() = float64Array.size

    constructor(count: Int, initializer: Initializer<Float64>) : this(
        KFloat64Array(count) { index -> initializer(index).unwrapFloat64() })

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is Float64Array) {
            return false
        }

        if (!float64Array.contentEquals(other.float64Array)) {
            return false
        }

        return true
    }

    override fun hashCode(): Int {
        return float64Array.contentHashCode()
    }

    override fun get(index: Int): Float64 {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        return Float64.of(float64Array[index])
    }

    override fun set(index: Int, element: Float64) {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        float64Array[index] = element.unwrapFloat64()
    }

    override fun contains(element: Float64): Boolean {
        return float64Array.any { it == element.unwrapFloat64() }
    }

    private fun isIndexValid(index: Int): Boolean {
        return index in float64Array.indices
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
            return Float64Array(elements.size) { index -> elements[index] }
        }
    }
}