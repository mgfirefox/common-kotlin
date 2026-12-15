package io.mgfirefox.exception.iterator

import io.mgfirefox.data.string.utf.Utf16String

class CursorNotValidIteratorException : IteratorException {
    constructor(utf16Message: Utf16String) : super(utf16Message)

    constructor(stateNotValidIteratorException: KCursorNotValidIteratorException) : super(
        stateNotValidIteratorException)

    fun unwrapStateNotValidIteratorException(): KCursorNotValidIteratorException {
        return KCursorNotValidIteratorException(utf16Message.unwrapUtf16String())
    }
}