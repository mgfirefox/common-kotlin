package io.mgfirefox.data.array.bool

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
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
    override val count: Integer32
        get() = Integer32.of(booleanArray.size)

    constructor(count: Integer32, initializer: Initializer<Boolean>) : this(
        KBooleanArray(count.unwrapInteger32()) { index ->
            initializer(Integer32.of(index)).unwrapBoolean()
        })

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

    override fun get(index: Integer32): Boolean {
        if (!isIndexValid(index) == Boolean.TRUE) {
            throw IndexNotValidException(index, count)
        }

        return Boolean.of(booleanArray[index.unwrapInteger32()])
    }

    override fun set(index: Integer32, element: Boolean) {
        if (!isIndexValid(index) == Boolean.TRUE) {
            throw IndexNotValidException(index, count)
        }

        booleanArray[index.unwrapInteger32()] = element.unwrapBoolean()
    }

    override fun isContaining(element: Boolean): Boolean {
        return Boolean.of(element.unwrapBoolean() in booleanArray)
    }

    private fun isIndexValid(index: Integer32): Boolean {
        return Boolean.of(index.unwrapInteger32() in booleanArray.indices)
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
            return BooleanArray(
                Integer32.of(elements.size)) { index -> elements[index.unwrapInteger32()] }
        }
    }
}