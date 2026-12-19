package io.mgfirefox.data.number

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.`object`.arithmetic.Addend
import io.mgfirefox.`object`.arithmetic.Dividend
import io.mgfirefox.`object`.arithmetic.Minuend
import io.mgfirefox.`object`.arithmetic.Multiplicand
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.comparable.KComparable
import io.mgfirefox.utility.validation.validateDivisor

class Float64 private constructor(private val float64: KFloat64) : Number, Comparable<Float64>,
    Addend<Float64, Float64>, Minuend<Float64, Float64>, Multiplicand<Float64, Float64>,
    Dividend<Float64, Float64, Float64> {
    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is Number) {
            return Boolean.FALSE
        }

        if (float64 != other.toFloat64().float64) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    override fun equals(other: Any?): KBoolean {
        return isEqualTo(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        val integer64: Integer64 = toBits()

        return integer64.getHashCode()
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun compareWith(other: Float64): Integer32 {
        return Integer32.of(float64.compareTo(other.float64))
    }

    override fun plus(other: Float64): Float64 {
        return of(float64.plus(other.float64))
    }

    override fun plus1(): Float64 {
        return this + P1
    }

    override fun minus(subtrahend: Float64): Float64 {
        return of(float64.minus(subtrahend.float64))
    }

    override fun minus1(): Float64 {
        return this - P1
    }

    override fun times(multiplier: Float64): Float64 {
        return of(float64.times(multiplier.float64))
    }

    override fun timesP1(): Float64 {
        return this
    }

    override fun timesM1(): Float64 {
        return this * M1
    }

    override fun over(divisor: Float64): Float64 {
        validateDivisor(divisor, P0, M0)

        return of(float64.div(divisor.float64))
    }

    override fun getDivisionRemainder(divisor: Float64): Float64 {
        validateDivisor(divisor, P0, M0)

        return of(float64.rem(divisor.float64))
    }

    override fun unwrapComparable(): KComparable<Float64> {
        return this
    }

    override fun unwrapNumber(): KNumber {
        return unwrapFloat64()
    }

    fun unwrapFloat64(): KFloat64 {
        return float64
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of(float64.toString())

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    override fun toInteger8(): Integer8 {
        val integer8 = Integer8.of(float64.toInt().toByte())

        return integer8
    }

    override fun toInteger16(): Integer16 {
        val integer16 = Integer16.of(float64.toInt().toShort())

        return integer16
    }

    override fun toInteger32(): Integer32 {
        val integer32 = Integer32.of(float64.toInt())

        return integer32
    }

    override fun toInteger64(): Integer64 {
        val integer64 = Integer64.of(float64.toLong())

        return integer64
    }

    override fun toFloat32(): Float32 {
        val float32 = Float32.of(float64.toFloat())

        return float32
    }

    override fun toFloat64(): Float64 {
        return this
    }

    fun toBits(): Integer64 {
        return Integer64.of(float64.toBits())
    }

    companion object {
        @JvmField
        val M1: Float64 = of(-1.0)

        @JvmField
        val M0: Float64 = of(-0.0)
        @JvmField
        val P0: Float64 = of(0.0)

        @JvmField
        val P1: Float64 = of(1.0)

        @JvmField
        val MIN_VALUE: Float64 = of(KFloat64.MIN_VALUE)
        @JvmField
        val MAX_VALUE: Float64 = of(KFloat64.MAX_VALUE)

        @JvmField
        val BYTE_COUNT: Integer32 = Integer32.of(KFloat64.SIZE_BYTES)
        @JvmField
        val BIT_COUNT: Integer32 = Integer32.of(KFloat64.SIZE_BITS)

        @JvmStatic
        fun of(float64: KFloat64): Float64 {
            return Float64(float64)
        }

        @JvmStatic
        fun fromBits(bits: Integer64): Float64 {
            return of(KFloat64.fromBits(bits.unwrapInteger64()))
        }
    }
}