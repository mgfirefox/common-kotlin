package io.mgfirefox.data.array.character.utf

import io.mgfirefox.data.array.`object`.Array
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.character.utf.Utf32Character
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.array.ArrayInitializer
import io.mgfirefox.function.initializer.array.unwrapArrayInitializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.container.Container

class Utf32CharacterArray(private val utf32CharacterArray: KUtf32CharacterArray) :
    UtfCharacterArray, IndexAccessor<Utf32Character>, Container<Utf32Character> {
    override val count: Integer32
        get() = Integer32.of(utf32CharacterArray.size)

    constructor(count: Integer32, initializer: ArrayInitializer<Utf32Character>) : this(
        KUtf32CharacterArray(count.unwrapInteger32()) { index ->
            initializer.unwrapArrayInitializer()(index).unwrapUtf32Character()
        })

    override fun isEqualTo(other: Any?): Boolean {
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
        return isEqualTo(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        val hashCode = Integer32.of(utf32CharacterArray.contentHashCode())

        return hashCode
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun get(index: Integer32): Utf32Character {
        validateIndex(index)

        return Utf32Character.of(utf32CharacterArray[index.unwrapInteger32()])
    }

    override fun set(index: Integer32, element: Utf32Character) {
        validateIndex(index)

        utf32CharacterArray[index.unwrapInteger32()] = element.unwrapUtf32Character()
    }

    override fun isContaining(element: Utf32Character): Boolean {
        return Boolean.of(element.unwrapUtf32Character() in utf32CharacterArray)
    }

    fun unwrapUtf32CharacterArray(): KUtf32CharacterArray {
        return utf32CharacterArray
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of(utf32CharacterArray.contentToString())

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    private fun validateIndex(index: Integer32) {
        if (index.unwrapInteger32() in utf32CharacterArray.indices) {
            return
        }

        throw IndexNotValidException(index, count)
    }

    companion object {
        @JvmStatic
        fun of(vararg elements: Utf32Character): Utf32CharacterArray {
            return Utf32CharacterArray(
                Integer32.of(elements.size)) { index -> elements[index.unwrapInteger32()] }
        }

        @JvmStatic
        fun fromArray(array: Array<Utf32Character>): Utf32CharacterArray {
            return of(*array.unwrapArray())
        }
    }
}