package io.mgfirefox.exception.valid.argument

import io.mgfirefox.exception.valid.NotValidException

open class ArgumentNotValidException(
    val argumentName: String, val argumentValue: Any?, val reason: String
) : NotValidException("$argumentName ($argumentValue) is not valid. Reason: $reason") {

    fun unwrapArgumentNotValidException(): KArgumentNotValidException {
        return KArgumentNotValidException(message)
    }
}