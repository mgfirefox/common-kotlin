package io.mgfirefox.data.array.character.utf

import io.mgfirefox.data.array.`object`.Array
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.character.utf.Utf32Character
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.function.initializer.array.ArrayInitializer
import io.mgfirefox.function.initializer.array.unwrapArrayInitializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.accessor.index.indexes
import io.mgfirefox.utility.hash.HashCodeBuilder
import io.mgfirefox.utility.validation.validateIndex

class Utf32CharacterArray(private val utf32CharacterArray: KUtf32CharacterArray) :
    UtfCharacterArray, IndexAccessor<Utf32Character> {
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
        val builder = HashCodeBuilder()

        buildHashCode(builder)

        val hashCode = builder.build()

        return hashCode
    }

    private fun buildHashCode(builder: HashCodeBuilder) {
        for (index in utf32CharacterArray.indices) {
            val index32 = Integer32.of(index)

            val utf32Character: Utf32Character = this[index32]

            builder.add(utf32Character)
        }
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun get(index: Integer32): Utf32Character {
        validateIndex(index, indexes)

        return Utf32Character.of(utf32CharacterArray[index.unwrapInteger32()])
    }

    override fun set(index: Integer32, element: Utf32Character) {
        validateIndex(index, indexes)

        utf32CharacterArray[index.unwrapInteger32()] = element.unwrapUtf32Character()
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

    companion object {
        @JvmField
        val EMPTY: Utf32CharacterArray =
            Utf32CharacterArray(Integer32.U0) { Utf32Character.U0000_0000 }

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