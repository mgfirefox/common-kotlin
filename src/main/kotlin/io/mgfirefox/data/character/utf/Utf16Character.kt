package io.mgfirefox.data.character.utf

import io.mgfirefox.data.number.Integer32

class Utf16Character private constructor(private val utf16Character: KUtf16Character) :
    UtfCharacter {
    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is UtfCharacter) {
            return false
        }

        if (utf16Character != other.toUtf16Character().utf16Character) {
            return false
        }

        return true
    }

    override fun hashCode(): Int {
        return utf16Character.hashCode()
    }

    fun unwrapUtf16Character(): KUtf16Character {
        return utf16Character
    }

    override fun toString(): String {
        return utf16Character.toString()
    }

    override fun toUtf16Character(): Utf16Character {
        return this
    }

    override fun toUtf32Character(): Utf32Character {
        return Utf32Character.of(utf16Character.code)
    }

    fun toInteger32(): Integer32 {
        return Integer32.of(utf16Character.code)
    }

    companion object {
        @JvmStatic
        fun of(utf16Character: KUtf16Character): Utf16Character {
            return Utf16Character(utf16Character)
        }

        @JvmStatic
        fun of(utf32Character: KUtf32Character): Utf16Character {
            return of(utf32Character.toChar())
        }
    }
}