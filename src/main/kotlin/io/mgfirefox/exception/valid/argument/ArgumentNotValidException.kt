package io.mgfirefox.exception.valid.argument

import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.KRuntimeException
import io.mgfirefox.exception.RuntimeException

open class ArgumentNotValidException(
    val argumentName: Utf16String, val argumentValue: Any?, val reason: Utf16String
) : RuntimeException(Utf16String.of("$argumentName ($argumentValue) is not valid. Reason: ${
    if (reason.unwrapUtf16String().trim().isEmpty()) "Unspecified" else reason
}")) {
    override fun unwrapRuntimeException(): KRuntimeException {
        return unwrapArgumentNotValidException()
    }

    fun unwrapArgumentNotValidException(): KArgumentNotValidException {
        return KArgumentNotValidException(utf16Message.unwrapUtf16String())
    }
}