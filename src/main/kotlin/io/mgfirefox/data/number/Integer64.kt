package io.mgfirefox.data.number

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.comparable.KComparable
import io.mgfirefox.`object`.operand.arithmetic.Addend
import io.mgfirefox.`object`.operand.arithmetic.Dividend
import io.mgfirefox.`object`.operand.arithmetic.Minuend
import io.mgfirefox.`object`.operand.arithmetic.Multiplicand
import io.mgfirefox.`object`.operand.bit.BitShiftOperand
import io.mgfirefox.`object`.operand.bit.BitwiseOperand
import io.mgfirefox.utility.validation.validateDivisor

class Integer64 private constructor(private val integer64: KInteger64) : Number,
    Comparable<Integer64>, Addend<Integer64, Integer64>, Minuend<Integer64, Integer64>,
    Multiplicand<Integer64, Integer64>, Dividend<Integer64, Integer64, Integer64>,
    BitShiftOperand<Integer64>, BitwiseOperand<Integer64, Integer64> {
    override fun isEqualTo(other: Any?): Boolean {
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
        return isEqualTo(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        val hashCode = (this ushr Integer32.BIT_COUNT).toInteger32()

        return hashCode
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun compareWith(other: Integer64): Integer32 {
        return Integer32.of(integer64.compareTo(other.integer64))
    }

    override fun add(other: Integer64): Integer64 {
        return of(integer64 + other.integer64)
    }

    override fun addP1(): Integer64 {
        return this + P1
    }

    override fun subtract(subtrahend: Integer64): Integer64 {
        return of(integer64 - subtrahend.integer64)
    }

    override fun subtractP1(): Integer64 {
        return this - P1
    }

    override fun multiplyBy(multiplier: Integer64): Integer64 {
        return of(integer64 * multiplier.integer64)
    }

    override fun multiplyByM1(): Integer64 {
        return this * M1
    }

    override fun multiplyByU0(): Integer64 {
        return U0
    }

    override fun multiplyByP1(): Integer64 {
        return this
    }

    override fun divideBy(divisor: Integer64): Integer64 {
        validateDivisor(divisor, U0)

        return of(integer64 / divisor.integer64)
    }

    override fun getDivisionRemainder(divisor: Integer64): Integer64 {
        validateDivisor(divisor, U0)

        return of(integer64 % divisor.integer64)
    }

    override fun performBitLeftShift(count: Integer32): Integer64 {
        return of(integer64 shl count.unwrapInteger32())
    }

    override fun performBitRightShift(count: Integer32): Integer64 {
        return of(integer64 shr count.unwrapInteger32())
    }

    override fun performBitUnsignedRightShift(count: Integer32): Integer64 {
        return of(integer64 ushr count.unwrapInteger32())
    }

    override fun performBitNegation(): Integer64 {
        return of(integer64.inv())
    }

    override fun performBitConjunction(other: Integer64): Integer64 {
        return of(integer64 and other.integer64)
    }

    override fun performBitDisjunction(other: Integer64): Integer64 {
        return of(integer64 or other.integer64)
    }

    override fun performBitExclusiveDisjunction(other: Integer64): Integer64 {
        return of(integer64 xor other.integer64)
    }

    override fun unwrapComparable(): KComparable<Integer64> {
        return this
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
        @JvmField
        val M1: Integer64 = of(-1L)

        @JvmField
        val U0: Integer64 = of(0L)

        @JvmField
        val P1: Integer64 = of(1L)

        @JvmField
        val MIN_VALUE: Integer64 = of(KInteger64.MIN_VALUE)
        @JvmField
        val MAX_VALUE: Integer64 = of(KInteger64.MAX_VALUE)

        @JvmField
        val BYTE_COUNT: Integer32 = Integer32.of(KInteger64.SIZE_BYTES)
        @JvmField
        val BIT_COUNT: Integer32 = Integer32.of(KInteger64.SIZE_BITS)

        @JvmStatic
        fun of(integer64: KInteger64): Integer64 {
            return Integer64(integer64)
        }
    }
}