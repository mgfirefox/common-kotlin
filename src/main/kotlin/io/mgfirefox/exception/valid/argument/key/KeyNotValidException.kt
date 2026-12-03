package io.mgfirefox.exception.valid.argument.key

import io.mgfirefox.collection.set.ReadOnlySet
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.argument.ArgumentNotValidException

class KeyNotValidException(val key: Any?, val validKeys: ReadOnlySet<Any?>) :
    ArgumentNotValidException(Utf16String.of("Key"), key,
        Utf16String.of("Valid keys are $validKeys")) {
    fun unwrapKeyNotValidException(): KKeyNotValidException {
        return KKeyNotValidException(message)
    }
}