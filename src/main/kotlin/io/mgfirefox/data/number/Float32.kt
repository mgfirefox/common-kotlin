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

class Float32 private constructor(private val float32: KFloat32) : Number, Comparable<Float32>,
    Addend<Float32, Float32>, Minuend<Float32, Float32>, Multiplicand<Float32, Float32>,
    Dividend<Float32, Float32, Float32> {
    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is Number) {
            return Boolean.FALSE
        }

        if (float32 != other.toFloat32().float32) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    override fun equals(other: Any?): KBoolean {
        return isEqualTo(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        val hashCode = toBits()

        return hashCode
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun compareWith(other: Float32): Integer32 {
        return Integer32.of(float32.compareTo(other.float32))
    }

    override fun plus(other: Float32): Float32 {
        return of(float32.plus(other.float32))
    }

    override fun plus1(): Float32 {
        return this + P1
    }

    override fun minus(subtrahend: Float32): Float32 {
        return of(float32.minus(subtrahend.float32))
    }

    override fun minus1(): Float32 {
        return this - P1
    }

    override fun times(multiplier: Float32): Float32 {
        return of(float32.times(multiplier.float32))
    }

    override fun timesP1(): Float32 {
        return this
    }

    override fun timesM1(): Float32 {
        return this * M1
    }

    override fun over(divisor: Float32): Float32 {
        validateDivisor(divisor, P0, M0)

        return of(float32.div(divisor.float32))
    }

    override fun getDivisionRemainder(divisor: Float32): Float32 {
        validateDivisor(divisor, P0, M0)

        return of(float32.rem(divisor.float32))
    }

    override fun unwrapComparable(): KComparable<Float32> {
        return this
    }

    override fun unwrapNumber(): KNumber {
        return unwrapFloat32()
    }

    fun unwrapFloat32(): KFloat32 {
        return float32
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of(float32.toString())

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    override fun toInteger8(): Integer8 {
        val integer8 = Integer8.of(float32.toInt().toByte())

        return integer8
    }

    override fun toInteger16(): Integer16 {
        val integer16 = Integer16.of(float32.toInt().toShort())

        return integer16
    }

    override fun toInteger32(): Integer32 {
        val integer32 = Integer32.of(float32.toInt())

        return integer32
    }

    override fun toInteger64(): Integer64 {
        val integer64 = Integer64.of(float32.toLong())

        return integer64
    }

    override fun toFloat32(): Float32 {
        return this
    }

    override fun toFloat64(): Float64 {
        val float64 = Float64.of(float32.toDouble())

        return float64
    }

    fun toBits(): Integer32 {
        return Integer32.of(float32.toBits())
    }

    companion object {
        @JvmField
        val M1: Float32 = of(-1.0f)

        @JvmField
        val M0: Float32 = of(-0.0f)
        @JvmField
        val P0: Float32 = of(0.0f)

        @JvmField
        val P1: Float32 = of(1.0f)

        @JvmField
        val MIN_VALUE: Float32 = of(KFloat32.MIN_VALUE)
        @JvmField
        val MAX_VALUE: Float32 = of(KFloat32.MAX_VALUE)

        @JvmField
        val BYTE_COUNT: Integer32 = Integer32.of(KFloat32.SIZE_BYTES)
        @JvmField
        val BIT_COUNT: Integer32 = Integer32.of(KFloat32.SIZE_BITS)

        @JvmStatic
        fun of(float32: KFloat32): Float32 {
            return Float32(float32)
        }

        @JvmStatic
        fun fromBits(bits: Integer32): Float32 {
            return of(KFloat32.fromBits(bits.unwrapInteger32()))
        }
    }
}