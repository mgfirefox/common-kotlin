package io.mgfirefox.exception.iterator

import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.KRuntimeException
import io.mgfirefox.exception.KThrowable

class CursorNotValidException : IteratorException {
    constructor(utf16Message: Utf16String) : super(utf16Message)

    constructor(cursorNotValidException: KCursorNotValidException) : super(cursorNotValidException)

    override fun unwrapThrowable(): KThrowable {
        return unwrapRuntimeException()
    }

    override fun unwrapRuntimeException(): KRuntimeException {
        return unwrapCursorNotValidException()
    }

    fun unwrapCursorNotValidException(): KCursorNotValidException {
        return KCursorNotValidException(utf16Message.unwrapUtf16String())
    }
}