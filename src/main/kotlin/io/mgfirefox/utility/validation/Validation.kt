@file:JvmName("Validation")

package io.mgfirefox.utility.validation

import io.mgfirefox.collection.set.ReadOnlySet
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.arithmetic.DivisionByZeroException
import io.mgfirefox.exception.valid.argument.ArgumentNotValidException
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.exception.valid.argument.key.KeyNotValidException

fun Integer32.validateIndex(minIndex: Integer32, maxIndexExclusive: Integer32) {
    if (maxIndexExclusive < minIndex) {
        throw ArgumentNotValidException(Utf16String.of("maxIndexExclusive"), maxIndexExclusive,
            Utf16String.of("maxIndexExclusive must be more than minIndex ($minIndex)"))
    }

    if (this !in minIndex..<maxIndexExclusive) {
        throw IndexNotValidException(this, minIndex, maxIndexExclusive)
    }
}

fun Integer32.validateIndex(maxIndexExclusive: Integer32) {
    return this.validateIndex(Integer32.of(0), maxIndexExclusive)
}

fun Integer32.validateIndexForInsert(minIndex: Integer32, maxIndex: Integer32) {
    if (maxIndex < minIndex) {
        throw ArgumentNotValidException(Utf16String.of("maxIndex"), maxIndex,
            Utf16String.of("maxIndex must be more than minIndex ($minIndex)"))
    }

    if (this !in minIndex..<maxIndex) {
        throw IndexNotValidException(this, minIndex, maxIndex)
    }
}

fun Integer32.validateIndexForInsert(maxIndex: Integer32) {
    return this.validateIndexForInsert(Integer32.of(0), maxIndex)
}

fun Integer32.validateNonNegative(argumentName: Utf16String) {
    if (this >= Integer32.of(0)) {
        throw ArgumentNotValidException(argumentName, this,
            Utf16String.of("$argumentName must be non-negative"))
    }
}

fun <KeyT> KeyT.validateKey(keys: ReadOnlySet<KeyT>) {
    if (this !in keys) {
        throw KeyNotValidException(this, keys)
    }
}

fun <DivisorT> DivisorT.validateDivisor(p0Divisor: DivisorT, m0Divisor: DivisorT) {
    if (this == p0Divisor) {
        throw DivisionByZeroException(p0Divisor)
    }
    if (this == m0Divisor) {
        throw DivisionByZeroException(m0Divisor)
    }
}