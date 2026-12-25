package io.mgfirefox.exception.data.optional

import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.KRuntimeException

class EmptyValueException : OptionalException {
    constructor() : super(Utf16String.of("Empty value has been retrieved"))

    constructor(emptyValueException: KEmptyValueException) : super(emptyValueException)

    override fun unwrapRuntimeException(): KRuntimeException {
        return unwrapEmptyValueException()
    }

    fun unwrapEmptyValueException(): KEmptyValueException {
        return KEmptyValueException(utf16Message.unwrapUtf16String())
    }
}