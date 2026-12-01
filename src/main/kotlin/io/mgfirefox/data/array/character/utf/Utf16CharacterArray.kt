package io.mgfirefox.data.array.character.utf

import io.mgfirefox.data.character.utf.Utf16Character
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.Initializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.container.Container

class Utf16CharacterArray(private val array: KUtf16CharacterArray) : UtfCharacterArray,
    IndexAccessor<Utf16Character>, Container<Utf16Character> {
    override val count: Int
        get() = array.size

    constructor(count: Int, initializer: Initializer<Utf16Character>) : this(
        KUtf16CharacterArray(count) { index -> initializer(index).unwrapUtf16Character() })

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is Utf16CharacterArray) {
            return false
        }

        if (!array.contentEquals(other.array)) {
            return false
        }

        return true
    }

    override fun hashCode(): Int {
        return array.contentHashCode()
    }

    override fun get(index: Int): Utf16Character {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        return Utf16Character.of(array[index])
    }

    override fun set(index: Int, element: Utf16Character) {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        array[index] = element.unwrapUtf16Character()
    }

    override fun contains(element: Utf16Character): Boolean {
        return element.unwrapUtf16Character() in array
    }

    private fun isIndexValid(index: Int): Boolean {
        return index in array.indices
    }

    fun unwrapUtf16CharacterArray(): KUtf16CharacterArray {
        return array
    }

    override fun toString(): String {
        return array.contentToString()
    }

    companion object {
        @JvmStatic
        fun of(vararg elements: Utf16Character): Utf16CharacterArray {
            return Utf16CharacterArray(elements.size) { index -> elements[index] }
        }
    }
}