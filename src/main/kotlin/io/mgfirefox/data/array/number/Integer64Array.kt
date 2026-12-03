package io.mgfirefox.data.array.number

import io.mgfirefox.data.number.Integer64
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.Initializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.container.Container

class Integer64Array(private val integer64Array: KInteger64Array) : NumberArray,
    IndexAccessor<Integer64>, Container<Integer64> {
    override val count: Int
        get() = integer64Array.size

    constructor(count: Int, initializer: Initializer<Integer64>) : this(
        KInteger64Array(count) { index -> initializer(index).unwrapInteger64() })

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is Integer64Array) {
            return false
        }

        if (!integer64Array.contentEquals(other.integer64Array)) {
            return false
        }

        return true
    }

    override fun hashCode(): Int {
        return integer64Array.contentHashCode()
    }

    override fun get(index: Int): Integer64 {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        return Integer64.of(integer64Array[index])
    }

    override fun set(index: Int, element: Integer64) {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        integer64Array[index] = element.unwrapInteger64()
    }

    override fun contains(element: Integer64): Boolean {
        return element.unwrapInteger64() in integer64Array
    }

    private fun isIndexValid(index: Int): Boolean {
        return index in integer64Array.indices
    }

    fun unwrapInteger64Array(): KInteger64Array {
        return integer64Array
    }

    override fun toUtf16String(): Utf16String {
        return Utf16String.of(integer64Array.contentToString())
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    companion object {
        @JvmStatic
        fun of(vararg elements: Integer64): Integer64Array {
            return Integer64Array(elements.size) { index -> elements[index] }
        }
    }
}