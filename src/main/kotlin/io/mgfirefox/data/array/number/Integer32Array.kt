package io.mgfirefox.data.array.number

import io.mgfirefox.data.array.`object`.Array
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.array.ArrayInitializer
import io.mgfirefox.function.initializer.array.unwrapArrayInitializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.container.Container

class Integer32Array(private val integer32Array: KInteger32Array) : NumberArray,
    IndexAccessor<Integer32>, Container<Integer32> {
    override val count: Integer32
        get() = Integer32.of(integer32Array.size)

    constructor(count: Integer32, initializer: ArrayInitializer<Integer32>) : this(
        KInteger32Array(count.unwrapInteger32()) { index ->
            initializer.unwrapArrayInitializer()(index).unwrapInteger32()
        })

    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }
        if (other !is Integer32Array) {
            return Boolean.FALSE
        }

        if (!integer32Array.contentEquals(other.integer32Array)) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    override fun equals(other: Any?): KBoolean {
        return isEqualTo(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        val hashCode = Integer32.of(integer32Array.contentHashCode())

        return hashCode
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun get(index: Integer32): Integer32 {
        validateIndex(index)

        return Integer32.of(integer32Array[index.unwrapInteger32()])
    }

    override fun set(index: Integer32, element: Integer32) {
        validateIndex(index)

        integer32Array[index.unwrapInteger32()] = element.unwrapInteger32()
    }

    override fun isContaining(element: Integer32): Boolean {
        return Boolean.of(element.unwrapInteger32() in integer32Array)
    }

    fun unwrapInteger32Array(): KInteger32Array {
        return integer32Array
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of(integer32Array.contentToString())

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    private fun validateIndex(index: Integer32) {
        if (index.unwrapInteger32() in integer32Array.indices) {
            return
        }

        throw IndexNotValidException(index, count)
    }

    companion object {
        @JvmStatic
        fun of(vararg elements: Integer32): Integer32Array {
            return Integer32Array(
                Integer32.of(elements.size)) { index -> elements[index.unwrapInteger32()] }
        }

        @JvmStatic
        fun fromArray(array: Array<Integer32>): Integer32Array {
            return of(*array.unwrapArray())
        }
    }
}