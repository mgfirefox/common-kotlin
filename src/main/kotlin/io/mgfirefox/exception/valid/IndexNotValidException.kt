package io.mgfirefox.exception.valid

import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.KRuntimeException

class IndexNotValidException(
    val index: Integer32, val minValidIndex: Integer32, val maxValidIndexExclusive: Integer32
) : NotValidException(Utf16String.of("Index"), index,
    Utf16String.of("Valid index range is [$minValidIndex, $maxValidIndexExclusive)")) {
    constructor(index: Integer32, maxValidIndexExclusive: Integer32) : this(index, Integer32.U0,
        maxValidIndexExclusive)

    override fun unwrapRuntimeException(): KRuntimeException {
        return unwrapIndexNotValidException()
    }

    fun unwrapIndexNotValidException(): KIndexNotValidException {
        return KIndexNotValidException(utf16Message.unwrapUtf16String())
    }
}