package io.mgfirefox.exception.iterator

import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.KRuntimeException

class EmptyElementException : IteratorException {
    constructor() : super(Utf16String.of("Empty element has been retrieved"))

    constructor(emptyElementException: KEmptyElementException) : super(emptyElementException)

    override fun unwrapRuntimeException(): KRuntimeException {
        return unwrapEmptyElementException()
    }

    fun unwrapEmptyElementException(): KEmptyElementException {
        return KEmptyElementException(utf16Message.unwrapUtf16String())
    }
}