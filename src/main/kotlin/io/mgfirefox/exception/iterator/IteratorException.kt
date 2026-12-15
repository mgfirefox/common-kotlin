package io.mgfirefox.exception.iterator

import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.KRuntimeException
import io.mgfirefox.exception.RuntimeException
import io.mgfirefox.exception.Throwable

abstract class IteratorException : RuntimeException {
    constructor(utf16Message: Utf16String) : super(utf16Message)

    constructor(utf16Message: Utf16String, innerCause: Throwable?) : super(utf16Message, innerCause)

    constructor(runtimeException: KRuntimeException) : super(runtimeException)
}