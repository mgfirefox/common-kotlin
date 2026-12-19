@file:JvmName("IndexValidation")

package io.mgfirefox.utility.validation

import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.argument.ArgumentNotValidException
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException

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