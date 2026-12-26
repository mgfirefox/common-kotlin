package io.mgfirefox.data.character.utf

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.comparable.KComparable
import io.mgfirefox.`object`.operand.arithmetic.Addend
import io.mgfirefox.`object`.operand.arithmetic.Minuend

class Utf32Character private constructor(private val utf32Character: KUtf32Character) :
    UtfCharacter, Comparable<Utf32Character>, Addend<Utf32Character, Utf32Character>,
    Minuend<Utf32Character, Utf32Character> {
    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is UtfCharacter) {
            return Boolean.FALSE
        }

        if (utf32Character != other.toUtf32Character().utf32Character) {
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

    override fun compareWith(other: Utf32Character): Integer32 {
        return Integer32.of(utf32Character.compareTo(other.utf32Character))
    }

    override fun add(other: Utf32Character): Utf32Character {
        return of(utf32Character + other.utf32Character)
    }

    override fun addP1(): Utf32Character {
        return this + U0000_0001
    }

    override fun subtract(subtrahend: Utf32Character): Utf32Character {
        return of(utf32Character - subtrahend.utf32Character)
    }

    override fun subtractP1(): Utf32Character {
        return this - U0000_0001
    }

    override fun unwrapComparable(): KComparable<Utf32Character> {
        return this
    }

    fun unwrapUtf32Character(): KUtf32Character {
        return utf32Character
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of(utf32Character.toString())

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    override fun toUtf16Character(): Utf16Character {
        val utf16Character = Utf16Character.of(utf32Character.toChar())

        return utf16Character
    }

    override fun toUtf32Character(): Utf32Character {
        return this
    }

    fun toInteger32(): Integer32 {
        return Integer32.of(utf32Character)
    }

    companion object {
        @JvmField
        val U0000_0000: Utf32Character = Utf32Character(0)
        @JvmField
        val U0000_0001: Utf32Character = Utf32Character(1)

        @JvmField
        val MIN_VALUE: Utf32Character = of(KUtf32Character.MIN_VALUE)
        @JvmField
        val MAX_VALUE: Utf32Character = of(KUtf32Character.MAX_VALUE)

        @JvmField
        val BYTE_COUNT: Integer32 = Integer32.of(KUtf32Character.SIZE_BYTES)
        @JvmField
        val BIT_COUNT: Integer32 = Integer32.of(KUtf32Character.SIZE_BITS)

        @JvmStatic
        fun of(utf32Character: KUtf32Character): Utf32Character {
            return when (utf32Character) {
                0 -> U0000_0000
                1 -> U0000_0001

                else -> Utf32Character(utf32Character)
            }
        }

        @JvmStatic
        fun fromBits(bits: Integer32): Utf32Character {
            return of(bits.unwrapInteger32())
        }
    }
}