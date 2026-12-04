package io.mgfirefox.data.array.character.utf

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.character.utf.Utf16Character
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.Initializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.container.Container

class Utf16CharacterArray(private val utf16CharacterArray: KUtf16CharacterArray) :
    UtfCharacterArray, IndexAccessor<Utf16Character>, Container<Utf16Character> {
    override val count: Integer32
        get() = Integer32.of(utf16CharacterArray.size)

    constructor(count: Integer32, initializer: Initializer<Utf16Character>) : this(
        KUtf16CharacterArray(count.unwrapInteger32()) { index ->
            initializer(Integer32.of(index)).unwrapUtf16Character()
        })

    override fun equals(other: Any?): KBoolean {
        if (this === other) {
            return true
        }
        if (other !is Utf16CharacterArray) {
            return false
        }

        if (!utf16CharacterArray.contentEquals(other.utf16CharacterArray)) {
            return false
        }

        return true
    }

    override fun hashCode(): Int {
        return utf16CharacterArray.contentHashCode()
    }

    override fun get(index: Integer32): Utf16Character {
        if (!isIndexValid(index) == Boolean.TRUE) {
            throw IndexNotValidException(index, count)
        }

        return Utf16Character.of(utf16CharacterArray[index.unwrapInteger32()])
    }

    override fun set(index: Integer32, element: Utf16Character) {
        if (!isIndexValid(index) == Boolean.TRUE) {
            throw IndexNotValidException(index, count)
        }

        utf16CharacterArray[index.unwrapInteger32()] = element.unwrapUtf16Character()
    }

    override fun isContaining(element: Utf16Character): Boolean {
        return Boolean.of(element.unwrapUtf16Character() in utf16CharacterArray)
    }

    private fun isIndexValid(index: Integer32): Boolean {
        return Boolean.of(index.unwrapInteger32() in utf16CharacterArray.indices)
    }

    fun unwrapUtf16CharacterArray(): KUtf16CharacterArray {
        return utf16CharacterArray
    }

    override fun toUtf16String(): Utf16String {
        return Utf16String.of(utf16CharacterArray.contentToString())
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    companion object {
        @JvmStatic
        fun of(vararg elements: Utf16Character): Utf16CharacterArray {
            return Utf16CharacterArray(
                Integer32.of(elements.size)) { index -> elements[index.unwrapInteger32()] }
        }
    }
}