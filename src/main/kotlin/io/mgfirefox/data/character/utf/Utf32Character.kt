package io.mgfirefox.data.character.utf

import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.`object`.comparable.Comparable

class Utf32Character private constructor(private val utf32Character: KUtf32Character) :
    UtfCharacter, Comparable<Utf32Character> {
    override fun equals(other: Any?): KBoolean {
        if (this === other) {
            return true
        }
        if (other !is UtfCharacter) {
            return false
        }

        if (utf32Character != other.toUtf32Character().utf32Character) {
            return false
        }

        return true
    }

    override fun hashCode(): Int {
        return utf32Character.hashCode()
    }

    override fun compareWith(other: Utf32Character): Integer32 {
        return Integer32.of(utf32Character.compareTo(other.utf32Character))
    }

    fun unwrapUtf32Character(): KUtf32Character {
        return utf32Character
    }

    override fun toUtf16String(): Utf16String {
        return Utf16String.of(utf32Character.toString())
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    override fun toUtf16Character(): Utf16Character {
        return Utf16Character.of(utf32Character.toChar())
    }

    override fun toUtf32Character(): Utf32Character {
        return this
    }

    fun toInteger32(): Integer32 {
        return Integer32.of(utf32Character)
    }

    companion object {
        @JvmStatic
        val MIN_VALUE = of(KUtf32Character.MIN_VALUE)
        @JvmStatic
        val MAX_VALUE = of(KUtf32Character.MAX_VALUE)

        @JvmStatic
        val BYTE_COUNT = Integer32.of(KUtf32Character.SIZE_BYTES)
        @JvmStatic
        val BIT_COUNT = Integer32.of(KUtf32Character.SIZE_BITS)

        @JvmStatic
        fun of(utf32Character: KUtf32Character): Utf32Character {
            return Utf32Character(utf32Character)
        }

        @JvmStatic
        fun fromBits(bits: Integer32): Utf32Character {
            return of(bits.unwrapInteger32())
        }
    }
}