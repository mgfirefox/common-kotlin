package io.mgfirefox.data.array.`object`

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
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
    override val count: Integer32
        get() = Integer32.of(array.size)

    constructor(count: Integer32, initializer: Initializer<ElementT>) : this(
        KArray(count.unwrapInteger32()) { index -> initializer(Integer32.of(index)) })

    override fun isEqual(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }
        if (other !is Array<ElementT>) {
            return Boolean.FALSE
        }

        if (!array.contentEquals(other.array)) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    override fun equals(other: Any?): kotlin.Boolean {
        return isEqual(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        return Integer32.of(array.contentHashCode())
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun get(index: Integer32): ElementT {
        if (!isIndexValid(index) == Boolean.TRUE) {
            throw IndexNotValidException(index, count)
        }

        return array[index.unwrapInteger32()]
    }

    override fun set(index: Integer32, element: ElementT) {
        if (!isIndexValid(index) == Boolean.TRUE) {
            throw IndexNotValidException(index, count)
        }

        array[index.unwrapInteger32()] = element
    }

    override fun isContaining(element: ElementT): Boolean {
        return Boolean.of(element in array)
    }

    private fun isIndexValid(index: Integer32): Boolean {
        return Boolean.of(index.unwrapInteger32() in array.indices)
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
            return Array(Integer32.of(elements.size)) { index -> elements[index.unwrapInteger32()] }
        }
    }
}