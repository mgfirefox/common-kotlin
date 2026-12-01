package io.mgfirefox.data.character.utf

import io.mgfirefox.data.character.Character

interface UtfCharacter : Character {
    fun toUtf16Character(): Utf16Character
    fun toUtf32Character(): Utf32Character
}