package io.mgfirefox.exception

import io.mgfirefox.data.string.utf.Utf16String

class UnknownRuntimeException(private val runtimeException: KRuntimeException) :
    RuntimeException(Utf16String.of(runtimeException.message ?: ""),
        runtimeException.cause?.let { Throwable.of(it) }), Throwable {
    override fun unwrapThrowable(): KRuntimeException {
        return unwrapRuntimeException()
    }

    override fun unwrapRuntimeException(): KRuntimeException {
        return runtimeException
    }
}