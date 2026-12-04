package io.mgfirefox.data.number

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.`object`.comparable.Comparable

class Float64 private constructor(private val float64: KFloat64) : Number, Comparable<Float64> {
    override fun isEqual(other: Any?): Boolean {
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
        return isEqual(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        return Integer32.of(float64.hashCode())
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun compareWith(other: Float64): Integer32 {
        return Integer32.of(float64.compareTo(other.float64))
    }

    operator fun unaryPlus(): Float64 {
        return this
    }

    operator fun unaryMinus(): Float64 {
        return of(float64.unaryMinus())
    }

    operator fun plus(other: Integer32): Float64 {
        return of(float64.plus(other.unwrapInteger32()))
    }

    operator fun plus(other: Integer64): Float64 {
        return of(float64.plus(other.unwrapInteger64()))
    }

    operator fun plus(other: Float32): Float64 {
        return of(float64.plus(other.unwrapFloat32()))
    }

    operator fun plus(other: Float64): Float64 {
        return of(float64.plus(other.float64))
    }

    operator fun inc(): Float64 {
        return of(float64.inc())
    }

    operator fun dec(): Float64 {
        return of(float64.dec())
    }

    operator fun minus(other: Integer32): Float64 {
        return of(float64.minus(other.unwrapInteger32()))
    }

    operator fun minus(other: Integer64): Float64 {
        return of(float64.minus(other.unwrapInteger64()))
    }

    operator fun minus(other: Float32): Float64 {
        return of(float64.minus(other.unwrapFloat32()))
    }

    operator fun minus(other: Float64): Float64 {
        return of(float64.minus(other.float64))
    }

    operator fun times(other: Integer32): Float64 {
        return of(float64.times(other.unwrapInteger32()))
    }

    operator fun times(other: Integer64): Float64 {
        return of(float64.times(other.unwrapInteger64()))
    }

    operator fun times(other: Float32): Float64 {
        return of(float64.times(other.unwrapFloat32()))
    }

    operator fun times(other: Float64): Float64 {
        return of(float64.times(other.float64))
    }

    operator fun div(other: Integer32): Float64 {
        return of(float64.div(other.unwrapInteger32()))
    }

    operator fun div(other: Integer64): Float64 {
        return of(float64.div(other.unwrapInteger64()))
    }

    operator fun div(other: Float32): Float64 {
        return of(float64.div(other.unwrapFloat32()))
    }

    operator fun div(other: Float64): Float64 {
        return of(float64.div(other.float64))
    }

    operator fun rem(other: Integer32): Float64 {
        return of(float64.rem(other.unwrapInteger32()))
    }

    operator fun rem(other: Integer64): Float64 {
        return of(float64.rem(other.unwrapInteger64()))
    }

    operator fun rem(other: Float32): Float64 {
        return of(float64.rem(other.unwrapFloat32()))
    }

    operator fun rem(other: Float64): Float64 {
        return of(float64.rem(other.float64))
    }

    override fun unwrapNumber(): KNumber {
        return unwrapFloat64()
    }

    fun unwrapFloat64(): KFloat64 {
        return float64
    }

    override fun toUtf16String(): Utf16String {
        return Utf16String.of(float64.toString())
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    override fun toInteger8(): Integer8 {
        return Integer8.of(float64.toInt().toByte())
    }

    override fun toInteger16(): Integer16 {
        return Integer16.of(float64.toInt().toShort())
    }

    override fun toInteger32(): Integer32 {
        return Integer32.of(float64.toInt())
    }

    override fun toInteger64(): Integer64 {
        return Integer64.of(float64.toLong())
    }

    override fun toFloat32(): Float32 {
        return Float32.of(float64.toFloat())
    }

    override fun toFloat64(): Float64 {
        return this
    }

    companion object {
        @JvmStatic
        val MIN_VALUE = of(KFloat64.MIN_VALUE)
        @JvmStatic
        val MAX_VALUE = of(KFloat64.MAX_VALUE)

        @JvmStatic
        val BYTE_COUNT = Integer32.of(KFloat64.SIZE_BYTES)
        @JvmStatic
        val BIT_COUNT = Integer32.of(KFloat64.SIZE_BITS)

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