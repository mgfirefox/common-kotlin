package io.mgfirefox.data.character.utf

import io.mgfirefox.data.number.Integer32

class Utf32Character private constructor(private val utf32Character: KUtf32Character) :
    UtfCharacter {
    override fun equals(other: Any?): Boolean {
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

    fun unwrapUtf32Character(): KUtf32Character {
        return utf32Character
    }

    override fun toString(): String {
        return utf32Character.toString()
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
        fun of(utf32Character: KUtf32Character): Utf32Character {
            return Utf32Character(utf32Character)
        }
    }
}