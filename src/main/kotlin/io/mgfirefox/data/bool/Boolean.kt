package io.mgfirefox.data.bool

import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.comparable.KComparable
import io.mgfirefox.`object`.convertible.string.utf.Utf16StringConvertible
import io.mgfirefox.`object`.equatable.Equatable
import io.mgfirefox.`object`.operand.logical.LogicalOperand

class Boolean private constructor(private val boolean: KBoolean) : Equatable, Comparable<Boolean>,
    LogicalOperand<Boolean, Boolean>, Utf16StringConvertible {
    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return TRUE
        }

        if (other !is Boolean) {
            return FALSE
        }

        if (boolean != other.boolean) {
            return FALSE
        }

        return TRUE
    }

    override fun equals(other: Any?): KBoolean {
        return isEqualTo(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        val hashCode = Integer32.of(if (boolean) 1 else 0)

        return hashCode
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun compareWith(other: Boolean): Integer32 {
        return Integer32.of(boolean.compareTo(other.boolean))
    }

    override fun performNegation(): Boolean {
        return of(boolean.not())
    }

    override fun performConjunction(other: Boolean): Boolean {
        return of(boolean and other.boolean)
    }

    override fun performDisjunction(other: Boolean): Boolean {
        return of(boolean or other.boolean)
    }

    override fun performExclusiveDisjunction(other: Boolean): Boolean {
        return of(boolean xor other.boolean)
    }

    override fun unwrapComparable(): KComparable<Boolean> {
        return this
    }

    fun unwrapBoolean(): KBoolean {
        return boolean
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of(boolean.toString())

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    companion object {
        @JvmField
        val FALSE: Boolean = Boolean(false)
        @JvmField
        val TRUE: Boolean = Boolean(true)

        @JvmStatic
        fun of(boolean: KBoolean): Boolean {
            val boolean = if (boolean) TRUE else FALSE

            return boolean
        }
    }
}