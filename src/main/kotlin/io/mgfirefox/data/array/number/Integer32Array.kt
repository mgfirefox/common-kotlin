package io.mgfirefox.data.array.number

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.Initializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.container.Container

class Integer32Array(private val integer32Array: KInteger32Array) : NumberArray,
    IndexAccessor<Integer32>, Container<Integer32> {
    override val count: Integer32
        get() = Integer32.of(integer32Array.size)

    constructor(count: Integer32, initializer: Initializer<Integer32>) : this(
        KInteger32Array(count.unwrapInteger32()) { index ->
            initializer(Integer32.of(index)).unwrapInteger32()
        })

    override fun isEqual(other: Any?): Boolean {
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
        return isEqual(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        return Integer32.of(integer32Array.contentHashCode())
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun get(index: Integer32): Integer32 {
        if (!isIndexValid(index) == Boolean.TRUE) {
            throw IndexNotValidException(index, count)
        }

        return Integer32.of(integer32Array[index.unwrapInteger32()])
    }

    override fun set(index: Integer32, element: Integer32) {
        if (!isIndexValid(index) == Boolean.TRUE) {
            throw IndexNotValidException(index, count)
        }

        integer32Array[index.unwrapInteger32()] = element.unwrapInteger32()
    }

    override fun isContaining(element: Integer32): Boolean {
        return Boolean.of(element.unwrapInteger32() in integer32Array)
    }

    private fun isIndexValid(index: Integer32): Boolean {
        return Boolean.of(index.unwrapInteger32() in integer32Array.indices)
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
            return Integer32Array(
                Integer32.of(elements.size)) { index -> elements[index.unwrapInteger32()] }
        }
    }
}