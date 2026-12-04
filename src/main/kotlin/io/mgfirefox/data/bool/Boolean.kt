package io.mgfirefox.data.bool

import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.convertible.string.utf.Utf16StringConvertible
import io.mgfirefox.`object`.equatable.Equatable

class Boolean private constructor(private val boolean: KBoolean) : Equatable, Comparable<Boolean>,
    Utf16StringConvertible {
    override fun equals(other: Any?): KBoolean {
        if (this === other) {
            return true
        }
        if (other !is Boolean) {
            return false
        }

        if (boolean != other.boolean) {
            return false
        }

        return true
    }

    override fun hashCode(): Int {
        return boolean.hashCode()
    }

    override fun compareWith(other: Boolean): Integer32 {
        return Integer32.of(boolean.compareTo(other.boolean))
    }

    operator fun not(): Boolean {
        return of(boolean.not())
    }

    fun unwrapBoolean(): KBoolean {
        return boolean
    }

    override fun toUtf16String(): Utf16String {
        return Utf16String.of(boolean.toString())
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    companion object {
        @JvmStatic
        val FALSE = Boolean(false)
        @JvmStatic
        val TRUE = Boolean(true)

        @JvmStatic
        fun of(boolean: KBoolean): Boolean {
            if (boolean) {
                return TRUE
            }

            return FALSE
        }
    }
}