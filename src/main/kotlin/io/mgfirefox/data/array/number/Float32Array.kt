package io.mgfirefox.data.array.number

import io.mgfirefox.data.number.Float32
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.Initializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.container.Container

class Float32Array(private val array: KFloat32Array) : NumberArray, IndexAccessor<Float32>,
    Container<Float32> {
    override val count: Int
        get() = array.size

    constructor(count: Int, initializer: Initializer<Float32>) : this(
        KFloat32Array(count) { index -> initializer(index).unwrapFloat32() })

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is Float32Array) {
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

    override fun get(index: Int): Float32 {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        return Float32.of(array[index])
    }

    override fun set(index: Int, element: Float32) {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        array[index] = element.unwrapFloat32()
    }

    override fun contains(element: Float32): Boolean {
        return array.any { it == element.unwrapFloat32() }
    }

    private fun isIndexValid(index: Int): Boolean {
        return index in array.indices
    }

    fun unwrapFloat32Array(): KFloat32Array {
        return array
    }

    override fun toString(): String {
        return array.contentToString()
    }

    companion object {
        @JvmStatic
        fun of(vararg elements: Float32): Float32Array {
            return Float32Array(elements.size) { index -> elements[index] }
        }
    }
}