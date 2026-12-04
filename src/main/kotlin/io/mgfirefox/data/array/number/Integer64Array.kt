package io.mgfirefox.data.array.number

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.Integer64
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.Initializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.container.Container

class Integer64Array(private val integer64Array: KInteger64Array) : NumberArray,
    IndexAccessor<Integer64>, Container<Integer64> {
    override val count: Integer32
        get() = Integer32.of(integer64Array.size)

    constructor(count: Integer32, initializer: Initializer<Integer64>) : this(
        KInteger64Array(count.unwrapInteger32()) { index ->
            initializer(Integer32.of(index)).unwrapInteger64()
        })

    override fun isEqual(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }
        if (other !is Integer64Array) {
            return Boolean.FALSE
        }

        if (!integer64Array.contentEquals(other.integer64Array)) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    override fun equals(other: Any?): KBoolean {
        return isEqual(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        return Integer32.of(integer64Array.contentHashCode())
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun get(index: Integer32): Integer64 {
        if (!isIndexValid(index) == Boolean.TRUE) {
            throw IndexNotValidException(index, count)
        }

        return Integer64.of(integer64Array[index.unwrapInteger32()])
    }

    override fun set(index: Integer32, element: Integer64) {
        if (!isIndexValid(index) == Boolean.TRUE) {
            throw IndexNotValidException(index, count)
        }

        integer64Array[index.unwrapInteger32()] = element.unwrapInteger64()
    }

    override fun isContaining(element: Integer64): Boolean {
        return Boolean.of(element.unwrapInteger64() in integer64Array)
    }

    private fun isIndexValid(index: Integer32): Boolean {
        return Boolean.of(index.unwrapInteger32() in integer64Array.indices)
    }

    fun unwrapInteger64Array(): KInteger64Array {
        return integer64Array
    }

    override fun toUtf16String(): Utf16String {
        return Utf16String.of(integer64Array.contentToString())
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    companion object {
        @JvmStatic
        fun of(vararg elements: Integer64): Integer64Array {
            return Integer64Array(
                Integer32.of(elements.size)) { index -> elements[index.unwrapInteger32()] }
        }
    }
}