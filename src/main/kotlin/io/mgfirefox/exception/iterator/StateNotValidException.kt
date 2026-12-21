package io.mgfirefox.exception.iterator

import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.KRuntimeException
import io.mgfirefox.exception.KThrowable

class StateNotValidException : IteratorException {
    constructor(utf16Message: Utf16String) : super(utf16Message)

    constructor(stateNotValidException: KStateNotValidException) : super(stateNotValidException)

    override fun unwrapThrowable(): KThrowable {
        return unwrapRuntimeException()
    }

    override fun unwrapRuntimeException(): KRuntimeException {
        return unwrapStateNotValidException()
    }

    fun unwrapStateNotValidException(): KStateNotValidException {
        return KStateNotValidException(utf16Message.unwrapUtf16String())
    }
}