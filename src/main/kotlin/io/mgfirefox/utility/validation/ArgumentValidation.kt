@file:JvmName("ArgumentValidation")

package io.mgfirefox.utility.validation

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.ArgumentNotValidException
import io.mgfirefox.`object`.comparable.Comparable

fun <ElementT> ElementT.validateLessThanOrEqualTo(
    argumentName: Utf16String, otherName: Utf16String, other: ElementT
)
// @formatter:off
        where ElementT : Comparable<ElementT> { // @formatter:on
    if (this > other) {
        throw ArgumentNotValidException(argumentName, this,
            Utf16String.of("$argumentName must be less or equal to $otherName ($other)"))
    }
}

fun Integer32.validateNonNegative(argumentName: Utf16String) {
    if (this >= Integer32.U0) {
        throw ArgumentNotValidException(argumentName, this,
            Utf16String.of("$argumentName must be non-negative"))
    }
}

fun Boolean.validateFalse(argumentName: Utf16String) {
    if (this == Boolean.TRUE) {
        throw ArgumentNotValidException(argumentName, this,
            Utf16String.of("$argumentName must be false"))
    }
}

fun Boolean.validateTrue(argumentName: Utf16String) {
    if (!this == Boolean.TRUE) {
        throw ArgumentNotValidException(argumentName, this,
            Utf16String.of("$argumentName must be true"))
    }
}