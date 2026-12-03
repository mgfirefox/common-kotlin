package io.mgfirefox.data.array.number

import io.mgfirefox.data.number.Integer16
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.Initializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.container.Container

class Integer16Array(private val integer16Array: KInteger16Array) : NumberArray,
    IndexAccessor<Integer16>, Container<Integer16> {
    override val count: Int
        get() = integer16Array.size

    constructor(count: Int, initializer: Initializer<Integer16>) : this(
        KInteger16Array(count) { index -> initializer(index).unwrapInteger16() })

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is Integer16Array) {
            return false
        }

        if (!integer16Array.contentEquals(other.integer16Array)) {
            return false
        }

        return true
    }

    override fun hashCode(): Int {
        return integer16Array.contentHashCode()
    }

    override fun get(index: Int): Integer16 {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        return Integer16.of(integer16Array[index])
    }

    override fun set(index: Int, element: Integer16) {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        integer16Array[index] = element.unwrapInteger16()
    }

    override fun contains(element: Integer16): Boolean {
        return element.unwrapInteger16() in integer16Array
    }

    private fun isIndexValid(index: Int): Boolean {
        return index in integer16Array.indices
    }

    fun unwrapInteger16Array(): KInteger16Array {
        return integer16Array
    }

    override fun toUtf16String(): Utf16String {
        return Utf16String.of(integer16Array.contentToString())
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    companion object {
        @JvmStatic
        fun of(vararg elements: Integer16): Integer16Array {
            return Integer16Array(elements.size) { index -> elements[index] }
        }
    }
}