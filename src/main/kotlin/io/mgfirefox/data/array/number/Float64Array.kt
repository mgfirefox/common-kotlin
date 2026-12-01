package io.mgfirefox.data.array.number

import io.mgfirefox.data.number.Float64
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.Initializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.container.Container

class Float64Array(private val array: KFloat64Array) : NumberArray, IndexAccessor<Float64>,
    Container<Float64> {
    override val count: Int
        get() = array.size

    constructor(count: Int, initializer: Initializer<Float64>) : this(
        KFloat64Array(count) { index -> initializer(index).unwrapFloat64() })

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is Float64Array) {
            return false
        }

        if (!array.contentEquals(other.array)) {
            return false
        }

        return true
    }

    override fun hashCode(): Int {
        return array.contentHashCode()
    }

    override fun get(index: Int): Float64 {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        return Float64.of(array[index])
    }

    override fun set(index: Int, element: Float64) {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        array[index] = element.unwrapFloat64()
    }

    override fun contains(element: Float64): Boolean {
        return array.any { it == element.unwrapFloat64() }
    }

    private fun isIndexValid(index: Int): Boolean {
        return index in array.indices
    }

    fun unwrapFloat64Array(): KFloat64Array {
        return array
    }

    override fun toString(): String {
        return array.contentToString()
    }

    companion object {
        @JvmStatic
        fun of(vararg elements: Float64): Float64Array {
            return Float64Array(elements.size) { index -> elements[index] }
        }
    }
}