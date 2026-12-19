@file:JvmName("ArgumentValidation")

package io.mgfirefox.utility.validation

import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.argument.ArgumentNotValidException

fun validateNonNegative(argumentName: Utf16String, argumentValue: Integer32) {
    if (argumentValue >= Integer32.U0) {
        throw ArgumentNotValidException(argumentName, argumentValue,
            Utf16String.of("$argumentName must be non-negative"))
    }
}