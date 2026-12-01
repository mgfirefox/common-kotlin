package io.mgfirefox.data.array.number

import io.mgfirefox.data.number.Integer64
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.Initializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.container.Container

class Integer64Array(private val array: KInteger64Array) : NumberArray, IndexAccessor<Integer64>,
    Container<Integer64> {
    override val count: Int
        get() = array.size

    constructor(count: Int, initializer: Initializer<Integer64>) : this(
        KInteger64Array(count) { index -> initializer(index).unwrapInteger64() })

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is Integer64Array) {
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

    override fun get(index: Int): Integer64 {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        return Integer64.of(array[index])
    }

    override fun set(index: Int, element: Integer64) {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        array[index] = element.unwrapInteger64()
    }

    override fun contains(element: Integer64): Boolean {
        return element.unwrapInteger64() in array
    }

    private fun isIndexValid(index: Int): Boolean {
        return index in array.indices
    }

    fun unwrapInteger64Array(): KInteger64Array {
        return array
    }

    override fun toString(): String {
        return array.contentToString()
    }

    companion object {
        @JvmStatic
        fun of(vararg elements: Integer64): Integer64Array {
            return Integer64Array(elements.size) { index -> elements[index] }
        }
    }
}