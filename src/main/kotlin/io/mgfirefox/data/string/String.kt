package io.mgfirefox.data.string

import io.mgfirefox.data.array.character.CharacterArray
import io.mgfirefox.data.character.Character
import io.mgfirefox.`object`.accessor.index.ReadOnlyIndexAccessor
import io.mgfirefox.`object`.convertible.string.utf.Utf16StringConvertible
import io.mgfirefox.`object`.countable.Countable
import io.mgfirefox.`object`.equatable.Equatable

interface String<CharacterT, CharacterArrayT> : Countable, Equatable,
    ReadOnlyIndexAccessor<CharacterT>, Utf16StringConvertible
// @formatter:off
    where CharacterT : Character,
          CharacterArrayT : CharacterArray { // @formatter:on
    fun toCharacterArray(): CharacterArrayT
}