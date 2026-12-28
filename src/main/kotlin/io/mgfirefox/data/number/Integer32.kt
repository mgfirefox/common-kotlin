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

class Integer32 private constructor(private val integer32: KInteger32) : Number,
    Comparable<Integer32>, Addend<Integer32, Integer32>, Minuend<Integer32, Integer32>,
    Multiplicand<Integer32, Integer32>, Dividend<Integer32, Integer32, Integer32>,
    BitShiftOperand<Integer32>, BitwiseOperand<Integer32, Integer32> {
    override fun isEqualTo(other: Any?): Boolean {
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
        return isEqualTo(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        val hashCode = this

        return hashCode
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun compareWith(other: Integer32): Integer32 {
        return of(integer32.compareTo(other.integer32))
    }

    override fun add(other: Integer32): Integer32 {
        return of(integer32 + other.integer32)
    }

    override fun addP1(): Integer32 {
        return this + P1
    }

    override fun subtract(subtrahend: Integer32): Integer32 {
        return of(integer32 - subtrahend.integer32)
    }

    override fun subtractP1(): Integer32 {
        return this - P1
    }

    override fun multiplyBy(multiplier: Integer32): Integer32 {
        return of(integer32 * multiplier.integer32)
    }

    override fun multiplyByM1(): Integer32 {
        return this * M1
    }

    override fun multiplyByU0(): Integer32 {
        return U0
    }

    override fun multiplyByP1(): Integer32 {
        return this
    }

    override fun divideBy(divisor: Integer32): Integer32 {
        validateDivisor(divisor, U0)

        return of(integer32 / divisor.integer32)
    }

    override fun getDivisionRemainder(divisor: Integer32): Integer32 {
        validateDivisor(divisor, U0)

        return of(integer32 % divisor.integer32)
    }

    override fun performBitLeftShift(count: Integer32): Integer32 {
        return of(integer32 shl count.unwrapInteger32())
    }

    override fun performBitRightShift(count: Integer32): Integer32 {
        return of(integer32 shr count.unwrapInteger32())
    }

    override fun performBitUnsignedRightShift(count: Integer32): Integer32 {
        return of(integer32 ushr count.unwrapInteger32())
    }

    override fun performBitNegation(): Integer32 {
        return of(integer32.inv())
    }

    override fun performBitConjunction(other: Integer32): Integer32 {
        return of(integer32 and other.integer32)
    }

    override fun performBitDisjunction(other: Integer32): Integer32 {
        return of(integer32 or other.integer32)
    }

    override fun performBitExclusiveDisjunction(other: Integer32): Integer32 {
        return of(integer32 xor other.integer32)
    }

    override fun unwrapComparable(): KComparable<Integer32> {
        return this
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
        @JvmField
        val M1: Integer32 = of(-1)

        @JvmField
        val U0: Integer32 = of(0)

        @JvmField
        val P1: Integer32 = of(1)

        @JvmField
        val MIN_VALUE: Integer32 = of(KInteger32.MIN_VALUE)
        @JvmField
        val MAX_VALUE: Integer32 = of(KInteger32.MAX_VALUE)

        @JvmField
        val BYTE_COUNT: Integer32 = of(KInteger32.SIZE_BYTES)
        @JvmField
        val BIT_COUNT: Integer32 = of(KInteger32.SIZE_BITS)

        @JvmStatic
        fun of(integer32: KInteger32): Integer32 {
            return Integer32(integer32)
        }
    }
}