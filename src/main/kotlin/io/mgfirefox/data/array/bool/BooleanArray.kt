package io.mgfirefox.data.array.bool

import io.mgfirefox.data.array.`object`.Array
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.function.initializer.array.ArrayInitializer
import io.mgfirefox.function.initializer.array.unwrapArrayInitializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.accessor.index.indexes
import io.mgfirefox.`object`.convertible.string.utf.Utf16StringConvertible
import io.mgfirefox.`object`.countable.Countable
import io.mgfirefox.`object`.equatable.Equatable
import io.mgfirefox.utility.hash.HashCodeBuilder
import io.mgfirefox.utility.validation.validateIndex

class BooleanArray(private val booleanArray: KBooleanArray) : Countable, Equatable,
    IndexAccessor<Boolean>, Utf16StringConvertible {
    override val count: Integer32
        get() = Integer32.of(booleanArray.size)

    constructor(count: Integer32, initializer: ArrayInitializer<Boolean>) : this(
        KBooleanArray(count.unwrapInteger32()) { index ->
            initializer.unwrapArrayInitializer()(index).unwrapBoolean()
        })

    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is BooleanArray) {
            return Boolean.FALSE
        }

        if (!booleanArray.contentEquals(other.booleanArray)) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    override fun equals(other: Any?): KBoolean {
        return isEqualTo(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        val builder = HashCodeBuilder()

        buildHashCode(builder)

        val hashCode = builder.build()

        return hashCode
    }

    private fun buildHashCode(builder: HashCodeBuilder) {
        for (index in booleanArray.indices) {
            val index32 = Integer32.of(index)

            val boolean: Boolean = this[index32]

            builder.add(boolean)
        }
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun get(index: Integer32): Boolean {
        validateIndex(index, indexes)

        return Boolean.of(booleanArray[index.unwrapInteger32()])
    }

    override fun set(index: Integer32, element: Boolean) {
        validateIndex(index, indexes)

        booleanArray[index.unwrapInteger32()] = element.unwrapBoolean()
    }

    fun unwrapBooleanArray(): KBooleanArray {
        return booleanArray
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of(booleanArray.contentToString())

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    companion object {
        @JvmField
        val EMPTY: BooleanArray = BooleanArray(Integer32.U0) { Boolean.FALSE }

        @JvmStatic
        fun of(vararg elements: Boolean): BooleanArray {
            return BooleanArray(
                Integer32.of(elements.size)) { index -> elements[index.unwrapInteger32()] }
        }

        @JvmStatic
        fun fromArray(array: Array<Boolean>): BooleanArray {
            return of(*array.unwrapArray())
        }
    }
}