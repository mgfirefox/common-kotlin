package io.mgfirefox.data.array.number

import io.mgfirefox.data.number.Integer16
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.Initializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.container.Container

class Integer16Array(private val array: KInteger16Array) : NumberArray, IndexAccessor<Integer16>,
    Container<Integer16> {
    override val count: Int
        get() = array.size

    constructor(count: Int, initializer: Initializer<Integer16>) : this(
        KInteger16Array(count) { index -> initializer(index).unwrapInteger16() })

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is Integer16Array) {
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

    override fun get(index: Int): Integer16 {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        return Integer16.of(array[index])
    }

    override fun set(index: Int, element: Integer16) {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        array[index] = element.unwrapInteger16()
    }

    override fun contains(element: Integer16): Boolean {
        return element.unwrapInteger16() in array
    }

    private fun isIndexValid(index: Int): Boolean {
        return index in array.indices
    }

    fun unwrapInteger16Array(): KInteger16Array {
        return array
    }

    override fun toString(): String {
        return array.contentToString()
    }

    companion object {
        @JvmStatic
        fun of(vararg elements: Integer16): Integer16Array {
            return Integer16Array(elements.size) { index -> elements[index] }
        }
    }
}