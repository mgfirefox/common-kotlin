package io.mgfirefox.data.array.number

import io.mgfirefox.data.number.Integer8
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.Initializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.container.Container

class Integer8Array(private val integer8Array: KInteger8Array) : NumberArray,
    IndexAccessor<Integer8>, Container<Integer8> {
    override val count: Int
        get() = integer8Array.size

    constructor(count: Int, initializer: Initializer<Integer8>) : this(
        KInteger8Array(count) { index -> initializer(index).unwrapInteger8() })

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is Integer8Array) {
            return false
        }

        if (!integer8Array.contentEquals(other.integer8Array)) {
            return false
        }

        return true
    }

    override fun hashCode(): Int {
        return integer8Array.contentHashCode()
    }

    override fun get(index: Int): Integer8 {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        return Integer8.of(integer8Array[index])
    }

    override fun set(index: Int, element: Integer8) {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        integer8Array[index] = element.unwrapInteger8()
    }

    override fun contains(element: Integer8): Boolean {
        return element.unwrapInteger8() in integer8Array
    }

    private fun isIndexValid(index: Int): Boolean {
        return index in integer8Array.indices
    }

    fun unwrapInteger8Array(): KInteger8Array {
        return integer8Array
    }

    override fun toUtf16String(): Utf16String {
        return Utf16String.of(integer8Array.contentToString())
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    companion object {
        @JvmStatic
        fun of(vararg elements: Integer8): Integer8Array {
            return Integer8Array(elements.size) { index -> elements[index] }
        }
    }
}