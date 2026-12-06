package io.mgfirefox.data.number

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.`object`.comparable.Comparable

class Integer64 private constructor(private val integer64: KInteger64) : Number,
    Comparable<Integer64> {
    override fun isEqual(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is Number) {
            return Boolean.FALSE
        }

        if (integer64 != other.toInteger64().integer64) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    override fun equals(other: Any?): KBoolean {
        return isEqual(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        val hashCode = Integer32.of(integer64.hashCode())

        return hashCode
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun compareWith(other: Integer64): Integer32 {
        return Integer32.of(integer64.compareTo(other.integer64))
    }

    operator fun unaryPlus(): Integer64 {
        return this
    }

    operator fun unaryMinus(): Integer64 {
        return of(integer64.unaryMinus())
    }

    operator fun plus(other: Integer32): Integer64 {
        return of(integer64.plus(other.unwrapInteger32()))
    }

    operator fun plus(other: Integer64): Integer64 {
        return of(integer64.plus(other.integer64))
    }

    operator fun plus(other: Float32): Float32 {
        return Float32.of(integer64.plus(other.unwrapFloat32()))
    }

    operator fun plus(other: Float64): Float64 {
        return Float64.of(integer64.plus(other.unwrapFloat64()))
    }

    operator fun inc(): Integer64 {
        return of(integer64.inc())
    }

    operator fun dec(): Integer64 {
        return of(integer64.dec())
    }

    operator fun minus(other: Integer32): Integer64 {
        return of(integer64.minus(other.unwrapInteger32()))
    }

    operator fun minus(other: Integer64): Integer64 {
        return of(integer64.minus(other.integer64))
    }

    operator fun minus(other: Float32): Float32 {
        return Float32.of(integer64.minus(other.unwrapFloat32()))
    }

    operator fun minus(other: Float64): Float64 {
        return Float64.of(integer64.minus(other.unwrapFloat64()))
    }

    operator fun times(other: Integer32): Integer64 {
        return of(integer64.times(other.unwrapInteger32()))
    }

    operator fun times(other: Integer64): Integer64 {
        return of(integer64.times(other.integer64))
    }

    operator fun times(other: Float32): Float32 {
        return Float32.of(integer64.times(other.unwrapFloat32()))
    }

    operator fun times(other: Float64): Float64 {
        return Float64.of(integer64.times(other.unwrapFloat64()))
    }

    operator fun div(other: Integer32): Integer64 {
        return of(integer64.div(other.unwrapInteger32()))
    }

    operator fun div(other: Integer64): Integer64 {
        return of(integer64.div(other.integer64))
    }

    operator fun div(other: Float32): Float32 {
        return Float32.of(integer64.div(other.unwrapFloat32()))
    }

    operator fun div(other: Float64): Float64 {
        return Float64.of(integer64.div(other.unwrapFloat64()))
    }

    operator fun rem(other: Integer32): Integer64 {
        return of(integer64.rem(other.unwrapInteger32()))
    }

    operator fun rem(other: Integer64): Integer64 {
        return of(integer64.rem(other.integer64))
    }

    operator fun rem(other: Float32): Float32 {
        return Float32.of(integer64.rem(other.unwrapFloat32()))
    }

    operator fun rem(other: Float64): Float64 {
        return Float64.of(integer64.rem(other.unwrapFloat64()))
    }

    infix fun shl(bitCount: Integer32): Integer64 {
        return of(integer64 shl bitCount.unwrapInteger32())
    }

    infix fun shr(bitCount: Integer32): Integer64 {
        return of(integer64 shr bitCount.unwrapInteger32())
    }

    infix fun ushr(bitCount: Integer32): Integer64 {
        return of(integer64 ushr bitCount.unwrapInteger32())
    }

    fun inv(): Integer64 {
        return of(integer64.inv())
    }

    infix fun and(other: Integer64): Integer64 {
        return of(integer64 and other.integer64)
    }

    infix fun or(other: Integer64): Integer64 {
        return of(integer64 or other.integer64)
    }

    infix fun xor(other: Integer64): Integer64 {
        return of(integer64 xor other.integer64)
    }

    override fun unwrapNumber(): KNumber {
        return unwrapInteger64()
    }

    fun unwrapInteger64(): KInteger64 {
        return integer64
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of(integer64.toString())

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    override fun toInteger8(): Integer8 {
        val integer8 = Integer8.of(integer64.toByte())

        return integer8
    }

    override fun toInteger16(): Integer16 {
        val integer16 = Integer16.of(integer64.toShort())

        return integer16
    }

    override fun toInteger32(): Integer32 {
        val integer32 = Integer32.of(integer64.toInt())

        return integer32
    }

    override fun toInteger64(): Integer64 {
        return this
    }

    override fun toFloat32(): Float32 {
        val float32 = Float32.of(integer64.toFloat())

        return float32
    }

    override fun toFloat64(): Float64 {
        val float64 = Float64.of(integer64.toDouble())

        return float64
    }

    companion object {
        @JvmStatic
        val MIN_VALUE = of(KInteger64.MIN_VALUE)
        @JvmStatic
        val MAX_VALUE = of(KInteger64.MAX_VALUE)

        @JvmStatic
        val BYTE_COUNT = Integer32.of(KInteger64.SIZE_BYTES)
        @JvmStatic
        val BIT_COUNT = Integer32.of(KInteger64.SIZE_BITS)

        @JvmStatic
        fun of(integer64: KInteger64): Integer64 {
            return Integer64(integer64)
        }
    }
}