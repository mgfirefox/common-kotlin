package io.mgfirefox.exception.valid.argument.key

import io.mgfirefox.collection.set.ReadOnlySet
import io.mgfirefox.exception.valid.argument.ArgumentNotValidException

class KeyNotValidException(val key: Any?, val validKeys: ReadOnlySet<Any?>) :
    ArgumentNotValidException("Key", key, "Valid keys are $validKeys") {

    fun unwrapKeyNotValidException(): KKeyNotValidException {
        return KKeyNotValidException(message)
    }
}