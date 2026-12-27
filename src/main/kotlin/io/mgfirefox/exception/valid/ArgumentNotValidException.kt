package io.mgfirefox.exception.valid

import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.KRuntimeException

class ArgumentNotValidException(
    val argumentName: Utf16String, val argumentValue: Any?, reason: Utf16String
) : NotValidException(argumentName, argumentValue, reason) {
    override fun unwrapRuntimeException(): KRuntimeException {
        return unwrapArgumentNotValidException()
    }

    fun unwrapArgumentNotValidException(): KArgumentNotValidException {
        return KArgumentNotValidException(utf16Message.unwrapUtf16String())
    }
}