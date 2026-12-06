package io.mgfirefox.data.number

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.`object`.comparable.Comparable

class Integer32 private constructor(private val integer32: KInteger32) : Number,
    Comparable<Integer32> {
    override fun isEqual(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is Number) {
            return Boolean.FALSE
        }

        if (integer32 != other.toInteger32().integer32) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    override fun equals(other: Any?): KBoolean {
        return isEqual(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        val hashCode = of(integer32.hashCode())

        return hashCode
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun compareWith(other: Integer32): Integer32 {
        return of(integer32.compareTo(other.integer32))
    }

    operator fun unaryPlus(): Integer32 {
        return this
    }

    operator fun unaryMinus(): Integer32 {
        return of(integer32.unaryMinus())
    }

    operator fun plus(other: Integer32): Integer32 {
        return of(integer32.plus(other.integer32))
    }

    operator fun plus(other: Integer64): Integer64 {
        return Integer64.of(integer32.plus(other.unwrapInteger64()))
    }

    operator fun plus(other: Float32): Float32 {
        return Float32.of(integer32.plus(other.unwrapFloat32()))
    }

    operator fun plus(other: Float64): Float64 {
        return Float64.of(integer32.plus(other.unwrapFloat64()))
    }

    operator fun inc(): Integer32 {
        return of(integer32.inc())
    }

    operator fun dec(): Integer32 {
        return of(integer32.dec())
    }

    operator fun minus(other: Integer32): Integer32 {
        return of(integer32.minus(other.integer32))
    }

    operator fun minus(other: Integer64): Integer64 {
        return Integer64.of(integer32.minus(other.unwrapInteger64()))
    }

    operator fun minus(other: Float32): Float32 {
        return Float32.of(integer32.minus(other.unwrapFloat32()))
    }

    operator fun minus(other: Float64): Float64 {
        return Float64.of(integer32.minus(other.unwrapFloat64()))
    }

    operator fun times(other: Integer32): Integer32 {
        return of(integer32.times(other.integer32))
    }

    operator fun times(other: Integer64): Integer64 {
        return Integer64.of(integer32.times(other.unwrapInteger64()))
    }

    operator fun times(other: Float32): Float32 {
        return Float32.of(integer32.times(other.unwrapFloat32()))
    }

    operator fun times(other: Float64): Float64 {
        return Float64.of(integer32.times(other.unwrapFloat64()))
    }

    operator fun div(other: Integer32): Integer32 {
        return of(integer32.div(other.integer32))
    }

    operator fun div(other: Integer64): Integer64 {
        return Integer64.of(integer32.div(other.unwrapInteger64()))
    }

    operator fun div(other: Float32): Float32 {
        return Float32.of(integer32.div(other.unwrapFloat32()))
    }

    operator fun div(other: Float64): Float64 {
        return Float64.of(integer32.div(other.unwrapFloat64()))
    }

    operator fun rem(other: Integer32): Integer32 {
        return of(integer32.rem(other.integer32))
    }

    operator fun rem(other: Integer64): Integer64 {
        return Integer64.of(integer32.rem(other.unwrapInteger64()))
    }

    operator fun rem(other: Float32): Float32 {
        return Float32.of(integer32.rem(other.unwrapFloat32()))
    }

    operator fun rem(other: Float64): Float64 {
        return Float64.of(integer32.rem(other.unwrapFloat64()))
    }

    infix fun shl(bitCount: Integer32): Integer32 {
        return of(integer32 shl bitCount.unwrapInteger32())
    }

    infix fun shr(bitCount: Integer32): Integer32 {
        return of(integer32 shr bitCount.unwrapInteger32())
    }

    infix fun ushr(bitCount: Integer32): Integer32 {
        return of(integer32 ushr bitCount.unwrapInteger32())
    }

    fun inv(): Integer32 {
        return of(integer32.inv())
    }

    infix fun and(other: Integer32): Integer32 {
        return of(integer32 and other.integer32)
    }

    infix fun or(other: Integer32): Integer32 {
        return of(integer32 or other.integer32)
    }

    infix fun xor(other: Integer32): Integer32 {
        return of(integer32 xor other.integer32)
    }

    override fun unwrapNumber(): KNumber {
        return unwrapInteger32()
    }

    fun unwrapInteger32(): KInteger32 {
        return integer32
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of(integer32.toString())

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    override fun toInteger8(): Integer8 {
        val integer8 = Integer8.of(integer32.toByte())

        return integer8
    }

    override fun toInteger16(): Integer16 {
        val integer16 = Integer16.of(integer32.toShort())

        return integer16
    }

    override fun toInteger32(): Integer32 {
        return this
    }

    override fun toInteger64(): Integer64 {
        val integer64 = Integer64.of(integer32.toLong())

        return integer64
    }

    override fun toFloat32(): Float32 {
        val float32 = Float32.of(integer32.toFloat())

        return float32
    }

    override fun toFloat64(): Float64 {
        val float64 = Float64.of(integer32.toDouble())

        return float64
    }

    companion object {
        @JvmStatic
        val MIN_VALUE = of(KInteger32.MIN_VALUE)
        @JvmStatic
        val MAX_VALUE = of(KInteger32.MAX_VALUE)

        @JvmStatic
        val BYTE_COUNT = of(KInteger32.SIZE_BYTES)
        @JvmStatic
        val BIT_COUNT = of(KInteger32.SIZE_BITS)

        @JvmStatic
        fun of(integer32: KInteger32): Integer32 {
            return Integer32(integer32)
        }
    }
}