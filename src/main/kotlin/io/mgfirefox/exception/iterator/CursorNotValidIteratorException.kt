package io.mgfirefox.exception.iterator

import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.KRuntimeException
import io.mgfirefox.exception.KThrowable

class CursorNotValidIteratorException : IteratorException {
    constructor(utf16Message: Utf16String) : super(utf16Message)

    constructor(stateNotValidIteratorException: KCursorNotValidIteratorException) : super(
        stateNotValidIteratorException)

    override fun unwrapThrowable(): KThrowable {
        return unwrapRuntimeException()
    }

    override fun unwrapRuntimeException(): KRuntimeException {
        return unwrapStateNotValidIteratorException()
    }

    fun unwrapStateNotValidIteratorException(): KCursorNotValidIteratorException {
        return KCursorNotValidIteratorException(utf16Message.unwrapUtf16String())
    }
}