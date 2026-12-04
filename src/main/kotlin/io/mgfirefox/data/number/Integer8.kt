package io.mgfirefox.data.number

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.`object`.comparable.Comparable

class Integer8 private constructor(private val integer8: KInteger8) : Number, Comparable<Integer8> {
    override fun isEqual(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is Number) {
            return Boolean.FALSE
        }

        if (integer8 != other.toInteger8().integer8) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    override fun equals(other: Any?): KBoolean {
        return isEqual(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        return Integer32.of(integer8.hashCode())
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun compareWith(other: Integer8): Integer32 {
        return Integer32.of(integer8.compareTo(other.integer8))
    }

    override fun unwrapNumber(): KNumber {
        return unwrapInteger8()
    }

    fun unwrapInteger8(): KInteger8 {
        return integer8
    }

    override fun toUtf16String(): Utf16String {
        return Utf16String.of(integer8.toString())
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    override fun toInteger8(): Integer8 {
        return this
    }

    override fun toInteger16(): Integer16 {
        return Integer16.of(integer8.toShort())
    }

    override fun toInteger32(): Integer32 {
        return Integer32.of(integer8.toInt())
    }

    override fun toInteger64(): Integer64 {
        return Integer64.of(integer8.toLong())
    }

    override fun toFloat32(): Float32 {
        return Float32.of(integer8.toFloat())
    }

    override fun toFloat64(): Float64 {
        return Float64.of(integer8.toDouble())
    }

    companion object {
        @JvmStatic
        val MIN_VALUE = of(KInteger8.MIN_VALUE)
        @JvmStatic
        val MAX_VALUE = of(KInteger8.MAX_VALUE)

        @JvmStatic
        val BYTE_COUNT = Integer32.of(KInteger8.SIZE_BYTES)
        @JvmStatic
        val BIT_COUNT = Integer32.of(KInteger8.SIZE_BITS)

        @JvmStatic
        fun of(integer8: KInteger8): Integer8 {
            return Integer8(integer8)
        }

        @JvmStatic
        fun of(integer32: KInteger32): Integer8 {
            val integer8: KInteger8 = integer32.toByte()

            return of(integer8)
        }
    }
}