package io.mgfirefox.exception.valid.argument.key

import io.mgfirefox.collection.set.ReadOnlySet
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.KRuntimeException
import io.mgfirefox.exception.KThrowable
import io.mgfirefox.exception.valid.argument.ArgumentNotValidException

class KeyNotValidException(val key: Any?, val keys: ReadOnlySet<Any?>) :
    ArgumentNotValidException(Utf16String.of("Key"), key, Utf16String.of("Valid keys are $keys")) {
    override fun unwrapThrowable(): KThrowable {
        return unwrapRuntimeException()
    }

    override fun unwrapRuntimeException(): KRuntimeException {
        return unwrapArgumentNotValidException()
    }

    fun unwrapKeyNotValidException(): KKeyNotValidException {
        return KKeyNotValidException(message)
    }
}