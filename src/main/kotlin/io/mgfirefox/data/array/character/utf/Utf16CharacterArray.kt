package io.mgfirefox.data.array.character.utf

import io.mgfirefox.data.array.`object`.Array
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.character.utf.Utf16Character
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

class Utf16CharacterArray(private val utf16CharacterArray: KUtf16CharacterArray) :
    UtfCharacterArray, IndexAccessor<Utf16Character> {
    override val count: Integer32
        get() = Integer32.of(utf16CharacterArray.size)

    constructor(count: Integer32, initializer: ArrayInitializer<Utf16Character>) : this(
        KUtf16CharacterArray(count.unwrapInteger32()) { index ->
            initializer.unwrapArrayInitializer()(index).unwrapUtf16Character()
        })

    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is Utf16CharacterArray) {
            return Boolean.FALSE
        }

        if (!utf16CharacterArray.contentEquals(other.utf16CharacterArray)) {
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
        for (index in utf16CharacterArray.indices) {
            val index32 = Integer32.of(index)

            val utf16Character: Utf16Character = this[index32]

            builder.add(utf16Character)
        }
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun get(index: Integer32): Utf16Character {
        validateIndex(index, indexes)

        return Utf16Character.of(utf16CharacterArray[index.unwrapInteger32()])
    }

    override fun set(index: Integer32, element: Utf16Character) {
        validateIndex(index, indexes)

        utf16CharacterArray[index.unwrapInteger32()] = element.unwrapUtf16Character()
    }

    fun unwrapUtf16CharacterArray(): KUtf16CharacterArray {
        return utf16CharacterArray
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of(utf16CharacterArray.contentToString())

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    companion object {
        @JvmField
        val EMPTY: Utf16CharacterArray = Utf16CharacterArray(Integer32.U0) { Utf16Character.U0000 }

        @JvmStatic
        fun of(vararg elements: Utf16Character): Utf16CharacterArray {
            return Utf16CharacterArray(
                Integer32.of(elements.size)) { index -> elements[index.unwrapInteger32()] }
        }

        @JvmStatic
        fun fromArray(array: Array<Utf16Character>): Utf16CharacterArray {
            return of(*array.unwrapArray())
        }
    }
}