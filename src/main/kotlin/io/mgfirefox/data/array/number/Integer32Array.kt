package io.mgfirefox.data.array.number

import io.mgfirefox.data.number.Integer32
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.Initializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.container.Container

class Integer32Array(private val array: KInteger32Array) : NumberArray, IndexAccessor<Integer32>,
    Container<Integer32> {
    override val count: Int
        get() = array.size

    constructor(count: Int, initializer: Initializer<Integer32>) : this(
        KInteger32Array(count) { index -> initializer(index).unwrapInteger32() })

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is Integer32Array) {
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

    override fun get(index: Int): Integer32 {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        return Integer32.of(array[index])
    }

    override fun set(index: Int, element: Integer32) {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        array[index] = element.unwrapInteger32()
    }

    override fun contains(element: Integer32): Boolean {
        return element.unwrapInteger32() in array
    }

    private fun isIndexValid(index: Int): Boolean {
        return index in array.indices
    }

    fun unwrapInteger32Array(): KInteger32Array {
        return array
    }

    override fun toString(): String {
        return array.contentToString()
    }

    companion object {
        @JvmStatic
        fun of(vararg elements: Integer32): Integer32Array {
            return Integer32Array(elements.size) { index -> elements[index] }
        }
    }
}