@file:JvmName("Validation")

package io.mgfirefox.utility.validation

import io.mgfirefox.collection.set.ReadOnlySet
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.arithmetic.DivisionByZeroException
import io.mgfirefox.exception.valid.argument.ArgumentNotValidException
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.exception.valid.argument.key.KeyNotValidException

fun validateIndex(index: Integer32, minIndex: Integer32, maxIndexExclusive: Integer32) {
    if (maxIndexExclusive < minIndex) {
        throw ArgumentNotValidException(Utf16String.of("maxIndexExclusive"), maxIndexExclusive,
            Utf16String.of("maxIndexExclusive must be more than minIndex ($minIndex)"))
    }

    if (index !in minIndex..<maxIndexExclusive) {
        throw IndexNotValidException(index, minIndex, maxIndexExclusive)
    }
}

fun validateIndex(index: Integer32, maxIndexExclusive: Integer32) {
    return validateIndex(index, Integer32.P0, maxIndexExclusive)
}

fun validateIndexForInsert(index: Integer32, minIndex: Integer32, maxIndex: Integer32) {
    if (maxIndex < minIndex) {
        throw ArgumentNotValidException(Utf16String.of("maxIndex"), maxIndex,
            Utf16String.of("maxIndex must be more than minIndex ($minIndex)"))
    }

    if (index !in minIndex..<maxIndex) {
        throw IndexNotValidException(index, minIndex, maxIndex)
    }
}

fun validateIndexForInsert(index: Integer32, maxIndex: Integer32) {
    return validateIndexForInsert(index, Integer32.P0, maxIndex)
}

fun validateNonNegative(argumentName: Utf16String, argumentValue: Integer32) {
    if (argumentValue >= Integer32.P0) {
        throw ArgumentNotValidException(argumentName, argumentValue,
            Utf16String.of("$argumentName must be non-negative"))
    }
}

fun <KeyT> validateKey(key: KeyT, keys: ReadOnlySet<KeyT>) {
    if (key !in keys) {
        throw KeyNotValidException(key, keys)
    }
}

fun <DivisorT> validateDivisor(divisor: DivisorT, p0Divisor: DivisorT, m0Divisor: DivisorT) {
    if (divisor == p0Divisor) {
        throw DivisionByZeroException(p0Divisor)
    }
    if (divisor == m0Divisor) {
        throw DivisionByZeroException(m0Divisor)
    }
}