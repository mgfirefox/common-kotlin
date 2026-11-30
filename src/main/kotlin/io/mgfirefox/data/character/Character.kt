package io.mgfirefox.data.character

import io.mgfirefox.`object`.convertible.StringConvertible
import io.mgfirefox.`object`.equatable.Equatable

interface Character : Equatable, StringConvertible {

    fun toUtf16Character(): Utf16Character
    fun toUtf32Character(): Utf32Character
}