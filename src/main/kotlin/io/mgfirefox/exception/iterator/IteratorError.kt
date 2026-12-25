package io.mgfirefox.exception.iterator

import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.Error
import io.mgfirefox.exception.KError

class IteratorError(utf16Message: Utf16String) : Error(utf16Message) {
    override fun unwrapError(): KError {
        return this
    }
}