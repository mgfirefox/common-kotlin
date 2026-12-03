package io.mgfirefox.data.array.bool

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.Initializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.container.Container
import io.mgfirefox.`object`.convertible.string.utf.Utf16StringConvertible
import io.mgfirefox.`object`.countable.Countable
import io.mgfirefox.`object`.equatable.Equatable

class BooleanArray(private val booleanArray: KBooleanArray) : Countable, Equatable,
    IndexAccessor<Boolean>, Container<Boolean>, Utf16StringConvertible {
    override val count: Int
        get() = booleanArray.size

    constructor(count: Int, initializer: Initializer<Boolean>) : this(
        KBooleanArray(count) { index -> initializer(index).unwrapBoolean() })

    override fun equals(other: Any?): KBoolean {
        if (this === other) {
            return true
        }
        if (other !is BooleanArray) {
            return false
        }

        if (!booleanArray.contentEquals(other.booleanArray)) {
            return false
        }

        return true
    }

    override fun hashCode(): Int {
        return booleanArray.contentHashCode()
    }

    override fun get(index: Int): Boolean {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        return Boolean.of(booleanArray[index])
    }

    override fun set(index: Int, element: Boolean) {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        booleanArray[index] = element.unwrapBoolean()
    }

    override fun contains(element: Boolean): KBoolean {
        return element.unwrapBoolean() in booleanArray
    }

    private fun isIndexValid(index: Int): KBoolean {
        return index in booleanArray.indices
    }

    fun unwrapBooleanArray(): KBooleanArray {
        return booleanArray
    }

    override fun toUtf16String(): Utf16String {
        return Utf16String.of(booleanArray.contentToString())
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    companion object {
        @JvmStatic
        fun of(vararg elements: Boolean): BooleanArray {
            return BooleanArray(elements.size) { index -> elements[index] }
        }
    }
}