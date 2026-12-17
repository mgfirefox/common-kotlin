package io.mgfirefox.data.optional

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.data.optional.EmptyValueException
import io.mgfirefox.`object`.convertible.string.utf.Utf16StringConvertible

class Optional<out ValueT> private constructor(val hasValue: Boolean, private val _value: ValueT?) :
    Utf16StringConvertible {
    val value: ValueT
        get() {
            if (!hasValue.unwrapBoolean()) {
                throw EmptyValueException()
            }

            return _value!!
        }

    private constructor() : this(Boolean.FALSE, null)

    private constructor(value: ValueT) : this(Boolean.TRUE, value)

    fun unwrapOptional(): ValueT? {
        return _value
    }

    override fun toUtf16String(): Utf16String {
        val utf16String =
            Utf16String.of(if (hasValue.unwrapBoolean()) "($value)" else "EMPTY_VALUE")

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    companion object {
        @JvmField
        val EMPTY: Optional<Nothing> = Optional()

        @JvmStatic
        fun <ValueT> of(value: ValueT): Optional<ValueT> {
            return Optional(value)
        }

        @JvmStatic
        fun <ValueT> ofEmpty(): Optional<ValueT> {
            return EMPTY
        }
    }
}