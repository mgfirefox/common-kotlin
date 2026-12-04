package io.mgfirefox.data.number

import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.`object`.comparable.Comparable

class Integer16 private constructor(private val integer16: KInteger16) : Number,
    Comparable<Integer16> {
    override fun equals(other: Any?): KBoolean {
        if (this === other) {
            return true
        }

        if (other !is Number) {
            return false
        }

        if (integer16 != other.toInteger16().integer16) {
            return false
        }

        return true
    }

    override fun hashCode(): Int {
        return integer16.hashCode()
    }

    override fun compareWith(other: Integer16): Integer32 {
        return Integer32.of(integer16.compareTo(other.integer16))
    }

    override fun unwrapNumber(): KNumber {
        return unwrapInteger16()
    }

    fun unwrapInteger16(): KInteger16 {
        return integer16
    }

    override fun toUtf16String(): Utf16String {
        return Utf16String.of(integer16.toString())
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    override fun toInteger8(): Integer8 {
        return Integer8.of(integer16.toByte())
    }

    override fun toInteger16(): Integer16 {
        return this
    }

    override fun toInteger32(): Integer32 {
        return Integer32.of(integer16.toInt())
    }

    override fun toInteger64(): Integer64 {
        return Integer64.of(integer16.toLong())
    }

    override fun toFloat32(): Float32 {
        return Float32.of(integer16.toFloat())
    }

    override fun toFloat64(): Float64 {
        return Float64.of(integer16.toDouble())
    }

    companion object {
        @JvmStatic
        val MIN_VALUE = of(KInteger16.MIN_VALUE)
        @JvmStatic
        val MAX_VALUE = of(KInteger16.MAX_VALUE)

        @JvmStatic
        val BYTE_COUNT = Integer32.of(KInteger16.SIZE_BYTES)
        @JvmStatic
        val BIT_COUNT = Integer32.of(KInteger16.SIZE_BITS)

        @JvmStatic
        fun of(integer16: KInteger16): Integer16 {
            return Integer16(integer16)
        }

        @JvmStatic
        fun of(integer32: KInteger32): Integer16 {
            val integer16: KInteger16 = integer32.toShort()

            return of(integer16)
        }
    }
}