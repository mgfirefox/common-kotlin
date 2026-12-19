package io.mgfirefox.exception

import io.mgfirefox.data.string.utf.Utf16String

class UnknownError(private val error: KError) :
    Error(Utf16String.of(error.message ?: ""), error.cause?.let { Throwable.of(it) }), Throwable {
    override fun unwrapThrowable(): KError {
        return unwrapError()
    }

    override fun unwrapError(): KError {
        return error
    }
}