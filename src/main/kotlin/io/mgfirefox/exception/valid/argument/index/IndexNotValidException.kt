package io.mgfirefox.exception.valid.argument.index

import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.KRuntimeException
import io.mgfirefox.exception.KThrowable
import io.mgfirefox.exception.valid.argument.ArgumentNotValidException

class IndexNotValidException(
    val index: Integer32, val minValidIndex: Integer32, val maxValidIndexExclusive: Integer32
) : ArgumentNotValidException(Utf16String.of("Index"), index,
    Utf16String.of("Valid index range is [$minValidIndex, $maxValidIndexExclusive)")) {
    constructor(index: Integer32, maxValidIndexExclusive: Integer32) : this(index, Integer32.U0,
        maxValidIndexExclusive)

    override fun unwrapThrowable(): KThrowable {
        return unwrapRuntimeException()
    }

    override fun unwrapRuntimeException(): KRuntimeException {
        return unwrapArgumentNotValidException()
    }

    fun unwrapIndexNotValidException(): KIndexNotValidException {
        return KIndexNotValidException(message)
    }
}