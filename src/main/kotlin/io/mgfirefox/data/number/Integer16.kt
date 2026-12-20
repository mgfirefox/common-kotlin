package io.mgfirefox.data.number

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.comparable.KComparable

class Integer16 private constructor(private val integer16: KInteger16) : Number,
    Comparable<Integer16> {
    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is Number) {
            return Boolean.FALSE
        }

        if (integer16 != other.toInteger16().integer16) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    override fun equals(other: Any?): KBoolean {
        return isEqualTo(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        val hashCode = toInteger32()

        return hashCode
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun compareWith(other: Integer16): Integer32 {
        return Integer32.of(integer16.compareTo(other.integer16))
    }

    override fun unwrapComparable(): KComparable<Integer16> {
        return this
    }

    override fun unwrapNumber(): KNumber {
        return unwrapInteger16()
    }

    fun unwrapInteger16(): KInteger16 {
        return integer16
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of(integer16.toString())

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    override fun toInteger8(): Integer8 {
        val integer8 = Integer8.of(integer16.toByte())

        return integer8
    }

    override fun toInteger16(): Integer16 {
        return this
    }

    override fun toInteger32(): Integer32 {
        val integer32 = Integer32.of(integer16.toInt())

        return integer32
    }

    override fun toInteger64(): Integer64 {
        val integer64 = Integer64.of(integer16.toLong())

        return integer64
    }

    override fun toFloat32(): Float32 {
        val float32 = Float32.of(integer16.toFloat())

        return float32
    }

    override fun toFloat64(): Float64 {
        val float64 = Float64.of(integer16.toDouble())

        return float64
    }

    companion object {
        @JvmField
        val U0: Integer16 = of(0)

        @JvmField
        val MIN_VALUE: Integer16 = of(KInteger16.MIN_VALUE)
        @JvmField
        val MAX_VALUE: Integer16 = of(KInteger16.MAX_VALUE)

        @JvmField
        val BYTE_COUNT: Integer32 = Integer32.of(KInteger16.SIZE_BYTES)
        @JvmField
        val BIT_COUNT: Integer32 = Integer32.of(KInteger16.SIZE_BITS)

        @JvmStatic
        fun of(integer16: KInteger16): Integer16 {
            return Integer16(integer16)
        }

        @JvmStatic
        fun of(integer32: KInteger32): Integer16 {
            val integer16 = of(integer32.toShort())

            return integer16
        }
    }
}