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

class Utf16Character private constructor(private val utf16Character: KUtf16Character) :
    UtfCharacter, Comparable<Utf16Character>, Addend<Utf16Character, Utf16Character>,
    Minuend<Utf16Character, Utf16Character> {
    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is UtfCharacter) {
            return Boolean.FALSE
        }

        if (utf16Character != other.toUtf16Character().utf16Character) {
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

    override fun compareWith(other: Utf16Character): Integer32 {
        return Integer32.of(utf16Character.compareTo(other.utf16Character))
    }

    override fun add(other: Utf16Character): Utf16Character {
        val utf16Character = of(utf16Character + other.toInteger32().unwrapInteger32())

        return utf16Character
    }

    override fun addP1(): Utf16Character {
        return this + U0001
    }

    override fun subtract(subtrahend: Utf16Character): Utf16Character {
        return of(utf16Character - subtrahend.utf16Character)
    }

    override fun subtractP1(): Utf16Character {
        return this - U0001
    }

    override fun unwrapComparable(): KComparable<Utf16Character> {
        return this
    }

    fun unwrapUtf16Character(): KUtf16Character {
        return utf16Character
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of(utf16Character.toString())

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    override fun toUtf16Character(): Utf16Character {
        return this
    }

    override fun toUtf32Character(): Utf32Character {
        val utf32Character = Utf32Character.of(utf16Character.code)

        return utf32Character
    }

    fun toInteger32(): Integer32 {
        return Integer32.of(utf16Character.code)
    }

    companion object {
        @JvmField
        val U0000: Utf16Character = Utf16Character('\u0000')
        @JvmField
        val U0001: Utf16Character = Utf16Character('\u0001')

        @JvmField
        val MIN_VALUE: Utf16Character = of(KUtf16Character.MIN_VALUE)
        @JvmField
        val MAX_VALUE: Utf16Character = of(KUtf16Character.MAX_VALUE)

        @JvmField
        val BYTE_COUNT: Integer32 = Integer32.of(KUtf16Character.SIZE_BYTES)
        @JvmField
        val BIT_COUNT: Integer32 = Integer32.of(KUtf16Character.SIZE_BITS)

        @JvmStatic
        fun of(utf16Character: KUtf16Character): Utf16Character {
            return when (utf16Character) {
                '\u0000' -> U0000
                '\u0001' -> U0001

                else -> Utf16Character(utf16Character)
            }
        }

        @JvmStatic
        fun of(utf32Character: KUtf32Character): Utf16Character {
            val utf16Character = of(utf32Character.toChar())

            return utf16Character
        }

        @JvmStatic
        fun fromBits(bits: Integer32): Utf16Character {
            val utf16Character = bits.unwrapInteger32().toChar()

            return of(utf16Character)
        }
    }
}