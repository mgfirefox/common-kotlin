package io.mgfirefox.data.array.number

import io.mgfirefox.data.number.Integer8
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.Initializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.container.Container

class Integer8Array(private val array: KInteger8Array) : NumberArray, IndexAccessor<Integer8>,
    Container<Integer8> {
    override val count: Int
        get() = array.size

    constructor(count: Int, initializer: Initializer<Integer8>) : this(
        KInteger8Array(count) { index -> initializer(index).unwrapInteger8() })

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is Integer8Array) {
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

    override fun get(index: Int): Integer8 {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        return Integer8.of(array[index])
    }

    override fun set(index: Int, element: Integer8) {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        array[index] = element.unwrapInteger8()
    }

    override fun contains(element: Integer8): Boolean {
        return element.unwrapInteger8() in array
    }

    private fun isIndexValid(index: Int): Boolean {
        return index in array.indices
    }

    fun unwrapInteger8Array(): KInteger8Array {
        return array
    }

    override fun toString(): String {
        return array.contentToString()
    }

    companion object {
        @JvmStatic
        fun of(vararg elements: Integer8): Integer8Array {
            return Integer8Array(elements.size) { index -> elements[index] }
        }
    }
}