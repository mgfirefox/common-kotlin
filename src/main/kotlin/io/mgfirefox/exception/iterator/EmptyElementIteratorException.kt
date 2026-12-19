package io.mgfirefox.exception.iterator

import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.KRuntimeException
import io.mgfirefox.exception.KThrowable

class EmptyElementIteratorException : IteratorException {
    constructor() : super(Utf16String.of("Empty element has been retrieved"))

    constructor(emptyElementIteratorException: KEmptyElementIteratorException) : super(
        emptyElementIteratorException)

    override fun unwrapThrowable(): KThrowable {
        return unwrapRuntimeException()
    }

    override fun unwrapRuntimeException(): KRuntimeException {
        return unwrapEmptyElementIteratorException()
    }

    fun unwrapEmptyElementIteratorException(): KEmptyElementIteratorException {
        return KEmptyElementIteratorException(utf16Message.unwrapUtf16String())
    }
}