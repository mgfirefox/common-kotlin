package io.mgfirefox.data.array.character.utf

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.character.utf.Utf32Character
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.Initializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.container.Container

class Utf32CharacterArray(private val utf32CharacterArray: KUtf32CharacterArray) :
    UtfCharacterArray, IndexAccessor<Utf32Character>, Container<Utf32Character> {
    override val count: Integer32
        get() = Integer32.of(utf32CharacterArray.size)

    constructor(count: Integer32, initializer: Initializer<Utf32Character>) : this(
        KUtf32CharacterArray(count.unwrapInteger32()) { index ->
            initializer(Integer32.of(index)).unwrapUtf32Character()
        })

    override fun isEqual(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }
        if (other !is Utf32CharacterArray) {
            return Boolean.FALSE
        }

        if (!utf32CharacterArray.contentEquals(other.utf32CharacterArray)) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    override fun equals(other: Any?): KBoolean {
        return isEqual(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        return Integer32.of(utf32CharacterArray.contentHashCode())
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun get(index: Integer32): Utf32Character {
        if (!isIndexValid(index) == Boolean.TRUE) {
            throw IndexNotValidException(index, count)
        }

        return Utf32Character.of(utf32CharacterArray[index.unwrapInteger32()])
    }

    override fun set(index: Integer32, element: Utf32Character) {
        if (!isIndexValid(index) == Boolean.TRUE) {
            throw IndexNotValidException(index, count)
        }

        utf32CharacterArray[index.unwrapInteger32()] = element.unwrapUtf32Character()
    }

    override fun isContaining(element: Utf32Character): Boolean {
        return Boolean.of(element.unwrapUtf32Character() in utf32CharacterArray)
    }

    private fun isIndexValid(index: Integer32): Boolean {
        return Boolean.of(index.unwrapInteger32() in utf32CharacterArray.indices)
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
            return Utf32CharacterArray(
                Integer32.of(elements.size)) { index -> elements[index.unwrapInteger32()] }
        }
    }
}