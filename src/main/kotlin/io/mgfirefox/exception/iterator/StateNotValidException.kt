package io.mgfirefox.exception.iterator

import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.KRuntimeException

class StateNotValidException : IteratorException {
    constructor() : super(
        Utf16String.of("Iterator state is not valid. Reason: Element must be retrieved first"))

    constructor(stateNotValidException: KStateNotValidException) : super(stateNotValidException)

    override fun unwrapRuntimeException(): KRuntimeException {
        return unwrapStateNotValidException()
    }

    fun unwrapStateNotValidException(): KStateNotValidException {
        return KStateNotValidException(utf16Message.unwrapUtf16String())
    }
}