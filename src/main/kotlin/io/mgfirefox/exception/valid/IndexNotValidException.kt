package io.mgfirefox.exception.valid

import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.KRuntimeException
import io.mgfirefox.`object`.interval.Interval

class IndexNotValidException(
    val index: Integer32, val indexes: Interval<Integer32>
) : NotValidException(Utf16String.of("Index"), index,
    Utf16String.of("Valid index range is $indexes")) {

    override fun unwrapRuntimeException(): KRuntimeException {
        return unwrapIndexNotValidException()
    }

    fun unwrapIndexNotValidException(): KIndexNotValidException {
        return KIndexNotValidException(utf16Message.unwrapUtf16String())
    }
}