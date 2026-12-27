package io.mgfirefox.exception.valid

import io.mgfirefox.collection.set.ReadOnlySet
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.KRuntimeException

class KeyNotValidException(val key: Any?, val keys: ReadOnlySet<Any?>) :
    NotValidException(Utf16String.of("Key"), key, Utf16String.of("Valid keys are $keys")) {
    override fun unwrapRuntimeException(): KRuntimeException {
        return unwrapKeyNotValidException()
    }

    fun unwrapKeyNotValidException(): KKeyNotValidException {
        return KKeyNotValidException(utf16Message.unwrapUtf16String())
    }
}