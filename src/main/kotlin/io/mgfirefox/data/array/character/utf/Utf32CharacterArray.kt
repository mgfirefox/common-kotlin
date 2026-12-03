package io.mgfirefox.data.array.character.utf

import io.mgfirefox.data.character.utf.Utf32Character
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.Initializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.container.Container

class Utf32CharacterArray(private val utf32CharacterArray: KUtf32CharacterArray) :
    UtfCharacterArray, IndexAccessor<Utf32Character>, Container<Utf32Character> {
    override val count: Int
        get() = utf32CharacterArray.size

    constructor(count: Int, initializer: Initializer<Utf32Character>) : this(
        KUtf32CharacterArray(count) { index -> initializer(index).unwrapUtf32Character() })

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is Utf32CharacterArray) {
            return false
        }

        if (!utf32CharacterArray.contentEquals(other.utf32CharacterArray)) {
            return false
        }

        return true
    }

    override fun hashCode(): Int {
        return utf32CharacterArray.contentHashCode()
    }

    override fun get(index: Int): Utf32Character {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        return Utf32Character.of(utf32CharacterArray[index])
    }

    override fun set(index: Int, element: Utf32Character) {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        utf32CharacterArray[index] = element.unwrapUtf32Character()
    }

    override fun contains(element: Utf32Character): Boolean {
        return element.unwrapUtf32Character() in utf32CharacterArray
    }

    private fun isIndexValid(index: Int): Boolean {
        return index in utf32CharacterArray.indices
    }

    fun unwrapUtf32CharacterArray(): KUtf32CharacterArray {
        return utf32CharacterArray
    }

    override fun toUtf16String(): Utf16String {
        return Utf16String.of(utf32CharacterArray.contentToString())
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    companion object {
        @JvmStatic
        fun of(vararg elements: Utf32Character): Utf32CharacterArray {
            return Utf32CharacterArray(elements.size) { index -> elements[index] }
        }
    }
}