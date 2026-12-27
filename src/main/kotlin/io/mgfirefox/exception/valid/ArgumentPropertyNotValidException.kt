package io.mgfirefox.exception.valid

import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.KRuntimeException

class ArgumentPropertyNotValidException(
    val argumentName: Utf16String, val propertyName: Utf16String, val propertyValue: Any?,
    reason: Utf16String
) : NotValidException(Utf16String.of("$argumentName.$propertyName"), propertyValue, reason) {
    override fun unwrapRuntimeException(): KRuntimeException {
        return unwrapArgumentPropertyNotValidException()
    }

    fun unwrapArgumentPropertyNotValidException(): KArgumentPropertyNotValidException {
        return KArgumentPropertyNotValidException(utf16Message.unwrapUtf16String())
    }
}