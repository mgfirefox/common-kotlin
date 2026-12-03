package io.mgfirefox.data.string.utf

import io.mgfirefox.data.array.character.utf.UtfCharacterArray
import io.mgfirefox.data.character.utf.UtfCharacter
import io.mgfirefox.data.string.String

interface UtfString<CharacterT, CharacterArrayT> : String<CharacterT, CharacterArrayT>
// @formatter:off
    where CharacterT : UtfCharacter,
          CharacterArrayT : UtfCharacterArray // @formatter:on