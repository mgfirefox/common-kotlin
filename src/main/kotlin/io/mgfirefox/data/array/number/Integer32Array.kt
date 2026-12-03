package io.mgfirefox.data.array.number

import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.Initializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.container.Container

class Integer32Array(private val integer32Array: KInteger32Array) : NumberArray,
    IndexAccessor<Integer32>, Container<Integer32> {
    override val count: Int
        get() = integer32Array.size

    constructor(count: Int, initializer: Initializer<Integer32>) : this(
        KInteger32Array(count) { index -> initializer(index).unwrapInteger32() })

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is Integer32Array) {
            return false
        }

        if (!integer32Array.contentEquals(other.integer32Array)) {
            return false
        }

        return true
    }

    override fun hashCode(): Int {
        return integer32Array.contentHashCode()
    }

    override fun get(index: Int): Integer32 {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        return Integer32.of(integer32Array[index])
    }

    override fun set(index: Int, element: Integer32) {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        integer32Array[index] = element.unwrapInteger32()
    }

    override fun contains(element: Integer32): Boolean {
        return element.unwrapInteger32() in integer32Array
    }

    private fun isIndexValid(index: Int): Boolean {
        return index in integer32Array.indices
    }

    fun unwrapInteger32Array(): KInteger32Array {
        return integer32Array
    }

    override fun toUtf16String(): Utf16String {
        return Utf16String.of(integer32Array.contentToString())
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    companion object {
        @JvmStatic
        fun of(vararg elements: Integer32): Integer32Array {
            return Integer32Array(elements.size) { index -> elements[index] }
        }
    }
}