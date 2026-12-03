package io.mgfirefox.exception.valid.argument

import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.NotValidException

open class ArgumentNotValidException(
    val argumentName: Utf16String, val argumentValue: Any?, val reason: Utf16String
) : NotValidException(
    Utf16String.of("$argumentName ($argumentValue) is not valid. Reason: $reason")) {
    fun unwrapArgumentNotValidException(): KArgumentNotValidException {
        return KArgumentNotValidException(message)
    }
}