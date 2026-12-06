package io.mgfirefox.data.array.`object`

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.array.ArrayInitializer
import io.mgfirefox.function.initializer.array.unwrapArrayInitializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.container.Container
import io.mgfirefox.`object`.convertible.string.utf.Utf16StringConvertible
import io.mgfirefox.`object`.countable.Countable
import io.mgfirefox.`object`.equatable.Equatable

class Array<ElementT>(private val array: KArray<ElementT>) : Countable, Equatable,
    IndexAccessor<ElementT>, Container<ElementT>, Utf16StringConvertible {
    override val count: Integer32
        get() = Integer32.of(array.size)

    constructor(count: Integer32, initializer: ArrayInitializer<ElementT>) : this(
        KArray(count.unwrapInteger32(), initializer.unwrapArrayInitializer()))

    override fun isEqualTo(other: Any?): Boolean {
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
        return isEqualTo(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        val hashCode = Integer32.of(array.contentHashCode())

        return hashCode
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun get(index: Integer32): ElementT {
        validateIndex(index)

        return array[index.unwrapInteger32()]
    }

    override fun set(index: Integer32, element: ElementT) {
        validateIndex(index)

        array[index.unwrapInteger32()] = element
    }

    override fun isContaining(element: ElementT): Boolean {
        return Boolean.of(element in array)
    }

    fun unwrapArray(): KArray<ElementT> {
        return array
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of(array.contentToString())

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    private fun validateIndex(index: Integer32) {
        if (index.unwrapInteger32() in array.indices) {
            return
        }

        throw IndexNotValidException(index, count)
    }

    companion object {
        @JvmStatic
        fun <ElementT> of(vararg elements: ElementT): Array<ElementT> {
            return Array(Integer32.of(elements.size)) { index -> elements[index.unwrapInteger32()] }
        }
    }
}