package io.mgfirefox.exception

import io.mgfirefox.data.string.utf.Utf16String

class UnknownException(private val exception: KException) :
    Exception(Utf16String.of(exception.message ?: ""), exception.cause?.let { Throwable.of(it) }),
    Throwable {
    override fun unwrapThrowable(): KException {
        return unwrapException()
    }

    override fun unwrapException(): KException {
        return exception
    }
}