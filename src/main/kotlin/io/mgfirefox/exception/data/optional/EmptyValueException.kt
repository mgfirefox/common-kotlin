package io.mgfirefox.exception.data.optional

import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.KRuntimeException
import io.mgfirefox.exception.KThrowable
import io.mgfirefox.exception.RuntimeException

class EmptyValueException : RuntimeException {
    constructor() : super(Utf16String.of("Empty value has been retrieved"))

    constructor(emptyValueException: KEmptyValueException) : super(emptyValueException)

    override fun unwrapThrowable(): KThrowable {
        return unwrapRuntimeException()
    }

    override fun unwrapRuntimeException(): KRuntimeException {
        return unwrapEmptyValueException()
    }

    fun unwrapEmptyValueException(): KEmptyValueException {
        return KEmptyValueException(message)
    }
}