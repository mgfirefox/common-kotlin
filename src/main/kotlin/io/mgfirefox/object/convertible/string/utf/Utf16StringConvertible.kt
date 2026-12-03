package io.mgfirefox.`object`.convertible.string.utf

import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String

interface Utf16StringConvertible : UtfStringConvertible {
    fun toUtf16String(): Utf16String

    override fun toString(): KUtf16String
}