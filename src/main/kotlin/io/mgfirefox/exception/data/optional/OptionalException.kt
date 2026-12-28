package io.mgfirefox.exception.data.optional

import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.KRuntimeException
import io.mgfirefox.exception.RuntimeException
import io.mgfirefox.exception.Throwable

abstract class OptionalException : RuntimeException {
    protected constructor(utf16Message: Utf16String) : super(utf16Message)

    protected constructor(utf16Message: Utf16String, innerCause: Throwable?) : super(utf16Message,
        innerCause)

    protected constructor(runtimeException: KRuntimeException) : super(runtimeException)
}