package io.mgfirefox.data.array.`object`

import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.Initializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.container.Container
import io.mgfirefox.`object`.convertible.string.utf.Utf16StringConvertible
import io.mgfirefox.`object`.countable.Countable
import io.mgfirefox.`object`.equatable.Equatable

class Array<ElementT>(private val array: KArray<ElementT>) : Countable, Equatable,
    IndexAccessor<ElementT>, Container<ElementT>, Utf16StringConvertible {
    override val count: Int
        get() = array.size

    constructor(count: Int, initializer: Initializer<ElementT>) : this(
        KArray(count) { index -> initializer(index) })

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is Array<ElementT>) {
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

    override fun get(index: Int): ElementT {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        return array[index]
    }

    override fun set(index: Int, element: ElementT) {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        array[index] = element
    }

    override fun contains(element: ElementT): Boolean {
        return element in array
    }

    private fun isIndexValid(index: Int): Boolean {
        return index in array.indices
    }

    fun unwrapArray(): KArray<ElementT> {
        return array
    }

    override fun toUtf16String(): Utf16String {
        return Utf16String.of(array.contentToString())
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    companion object {
        @JvmStatic
        fun <ElementT> of(vararg elements: ElementT): Array<ElementT> {
            return Array(elements.size) { index -> elements[index] }
        }
    }
}