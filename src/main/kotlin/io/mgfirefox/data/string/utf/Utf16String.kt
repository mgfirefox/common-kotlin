package io.mgfirefox.data.string.utf

import io.mgfirefox.data.array.character.utf.Utf16CharacterArray
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.character.utf.Utf16Character
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.comparable.KComparable
import io.mgfirefox.utility.hash.HashCodeBuilder

class Utf16String private constructor(private val utf16String: KUtf16String) :
    UtfString<Utf16Character, Utf16CharacterArray>, Comparable<Utf16String> {
    override val count: Integer32
        get() = Integer32.of(utf16String.length)

    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is Utf16String) {
            return Boolean.FALSE
        }

        if (utf16String != other.utf16String) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    override fun equals(other: Any?): KBoolean {
        return isEqualTo(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        val builder = HashCodeBuilder()

        buildHashCode(builder)

        val hashCode = builder.build()

        return hashCode
    }

    private fun buildHashCode(builder: HashCodeBuilder) {
        builder.add(utf16String)
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun compareWith(other: Utf16String): Integer32 {
        return Integer32.of(utf16String.compareTo(other.utf16String))
    }

    override fun get(index: Integer32): Utf16Character {
        return Utf16Character.of(utf16String[index.unwrapInteger32()])
    }

    override fun unwrapComparable(): KComparable<Utf16String> {
        return this
    }

    fun unwrapUtf16String(): KUtf16String {
        return utf16String
    }

    override fun toUtf16String(): Utf16String {
        return this
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    override fun toCharacterArray(): Utf16CharacterArray {
        val utf16CharacterArray = Utf16CharacterArray(utf16String.toCharArray())

        return utf16CharacterArray
    }

    companion object {
        @JvmField
        val EMPTY: Utf16String = of("")

        @JvmStatic
        fun of(utf16String: KUtf16String): Utf16String {
            return Utf16String(utf16String)
        }

        @JvmStatic
        fun of(vararg characters: Utf16Character): Utf16String {
            val characterArray = Utf16CharacterArray(
                Integer32.of(characters.size)) { index -> characters[index.unwrapInteger32()] }

            return fromCharacterArray(characterArray)
        }

        @JvmStatic
        fun fromCharacterArray(characterArray: Utf16CharacterArray): Utf16String {
            val utf16String = of(String(characterArray.unwrapUtf16CharacterArray()))

            return utf16String
        }
    }
}