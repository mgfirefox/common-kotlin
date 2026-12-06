package io.mgfirefox.data.number

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.`object`.comparable.Comparable

class Float32 private constructor(private val float32: KFloat32) : Number, Comparable<Float32> {
    override fun isEqual(other: Any?): Boolean {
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
        return isEqual(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        val hashCode = Integer32.of(float32.hashCode())

        return hashCode
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun compareWith(other: Float32): Integer32 {
        return Integer32.of(float32.compareTo(other.float32))
    }

    operator fun unaryPlus(): Float32 {
        return this
    }

    operator fun unaryMinus(): Float32 {
        return of(float32.unaryMinus())
    }

    operator fun plus(other: Integer32): Float32 {
        return of(float32.plus(other.unwrapInteger32()))
    }

    operator fun plus(other: Integer64): Float32 {
        return of(float32.plus(other.unwrapInteger64()))
    }

    operator fun plus(other: Float32): Float32 {
        return of(float32.plus(other.float32))
    }

    operator fun plus(other: Float64): Float64 {
        return Float64.of(float32.plus(other.unwrapFloat64()))
    }

    operator fun inc(): Float32 {
        return of(float32.inc())
    }

    operator fun dec(): Float32 {
        return of(float32.dec())
    }

    operator fun minus(other: Integer32): Float32 {
        return of(float32.minus(other.unwrapInteger32()))
    }

    operator fun minus(other: Integer64): Float32 {
        return of(float32.minus(other.unwrapInteger64()))
    }

    operator fun minus(other: Float32): Float32 {
        return of(float32.minus(other.float32))
    }

    operator fun minus(other: Float64): Float64 {
        return Float64.of(float32.minus(other.unwrapFloat64()))
    }

    operator fun times(other: Integer32): Float32 {
        return of(float32.times(other.unwrapInteger32()))
    }

    operator fun times(other: Integer64): Float32 {
        return of(float32.times(other.unwrapInteger64()))
    }

    operator fun times(other: Float32): Float32 {
        return of(float32.times(other.float32))
    }

    operator fun times(other: Float64): Float64 {
        return Float64.of(float32.times(other.unwrapFloat64()))
    }

    operator fun div(other: Integer32): Float32 {
        return of(float32.div(other.unwrapInteger32()))
    }

    operator fun div(other: Integer64): Float32 {
        return of(float32.div(other.unwrapInteger64()))
    }

    operator fun div(other: Float32): Float32 {
        return of(float32.div(other.float32))
    }

    operator fun div(other: Float64): Float64 {
        return Float64.of(float32.div(other.unwrapFloat64()))
    }

    operator fun rem(other: Integer32): Float32 {
        return of(float32.rem(other.unwrapInteger32()))
    }

    operator fun rem(other: Integer64): Float32 {
        return of(float32.rem(other.unwrapInteger64()))
    }

    operator fun rem(other: Float32): Float32 {
        return of(float32.rem(other.float32))
    }

    operator fun rem(other: Float64): Float64 {
        return Float64.of(float32.rem(other.unwrapFloat64()))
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

    companion object {
        @JvmStatic
        val MIN_VALUE = of(KFloat32.MIN_VALUE)
        @JvmStatic
        val MAX_VALUE = of(KFloat32.MAX_VALUE)

        @JvmStatic
        val BYTE_COUNT = Integer32.of(KFloat32.SIZE_BYTES)
        @JvmStatic
        val BIT_COUNT = Integer32.of(KFloat32.SIZE_BITS)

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