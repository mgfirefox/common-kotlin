package io.mgfirefox.exception.iterator

import io.mgfirefox.data.string.utf.Utf16String

class EmptyElementIteratorException : IteratorException {
    constructor() : super(Utf16String.of("Empty element has been retrieved"))

    constructor(emptyElementIteratorException: KEmptyElementIteratorException) : super(
        emptyElementIteratorException)

    fun unwrapEmptyElementIteratorException(): KEmptyElementIteratorException {
        return KEmptyElementIteratorException(utf16Message.unwrapUtf16String())
    }
}