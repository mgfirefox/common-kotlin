package io.mgfirefox.exception.valid

import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.KRuntimeException
import io.mgfirefox.exception.RuntimeException

open class NotValidException : RuntimeException {
    constructor() : super()

    constructor(message: Utf16String) : super(message)

    constructor(runtimeException: KRuntimeException) : super(runtimeException)
}