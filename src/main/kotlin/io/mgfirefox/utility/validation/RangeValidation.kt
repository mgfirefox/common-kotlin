@file:JvmName("RangeValidation")

package io.mgfirefox.utility.validation

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.ArgumentNotValidException
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.operand.arithmetic.Addend

fun <ElementT> validateRange(first: ElementT, last: ElementT, difference: ElementT)
// @formatter:off
    where ElementT : Comparable<ElementT>, ElementT : Addend<ElementT, ElementT> { // @formatter:on
    if (first eql last == Boolean.TRUE) {
        return
    }

    val second: ElementT = first + difference

    if (isDifferenceZero(first, second) == Boolean.TRUE) {
        throw ArgumentNotValidException(Utf16String.of("difference"), difference,
            Utf16String.of("difference must be non-zero"))
    }

    if (first > last) {
        if (isDifferencePositive(first, second) == Boolean.TRUE) {
            throw ArgumentNotValidException(Utf16String.of("last"), last, Utf16String.of(
                "last must be more or equal to first ($first) when difference ($difference) is positive"))
        }
    }
    if (first < last) {
        if (isDifferenceNegative(first, second) == Boolean.TRUE) {
            throw ArgumentNotValidException(Utf16String.of("last"), last, Utf16String.of(
                "last must be less or equal to first ($first) when difference ($difference) is negative"))
        }
    }
}

private fun <ElementT> isDifferenceNegative(first: ElementT, second: ElementT): Boolean
// @formatter:off
    where ElementT : Comparable<ElementT> { // @foramtter:on
    if (second >= first) {
        return Boolean.FALSE
    }

    return Boolean.TRUE
}

private fun <ElementT> isDifferenceZero(first: ElementT, second: ElementT): Boolean
// @formatter:off
    where ElementT : Comparable<ElementT> { // @foramtter:on
    if (second neql first == Boolean.TRUE) {
        return Boolean.FALSE
    }

    return Boolean.TRUE
}

private fun <ElementT> isDifferencePositive(
    first: ElementT, second: ElementT
): Boolean
// @formatter:off
    where ElementT : Comparable<ElementT> { // @foramtter:on
    if (second <= first) {
        return Boolean.FALSE
    }

    return Boolean.TRUE
}