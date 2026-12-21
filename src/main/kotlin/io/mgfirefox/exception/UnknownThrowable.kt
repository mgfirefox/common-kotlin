package io.mgfirefox.exception

import io.mgfirefox.data.string.utf.Utf16String

class UnknownThrowable(private val throwable: KThrowable) :
    KThrowable(throwable.message ?: "", throwable.cause), Throwable {
    override val utf16Message: Utf16String
        get() = Utf16String.of(message ?: "")
    override val innerCause: Throwable? = cause?.let { Throwable.of(it) }

    override fun unwrapThrowable(): KThrowable {
        return throwable
    }
}