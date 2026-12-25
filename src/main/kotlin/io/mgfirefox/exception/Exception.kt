package io.mgfirefox.exception

import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String

abstract class Exception(
    final override val utf16Message: Utf16String, final override val innerCause: Throwable?
) : KException(), Throwable {
    final override val message: KUtf16String
        get() = utf16Message.unwrapUtf16String()
    final override val cause: KThrowable?
        get() = innerCause?.unwrapThrowable()

    constructor(utf16Message: Utf16String) : this(utf16Message, null)

    constructor(exception: KException) : this(Utf16String.of(exception.message ?: ""),
        exception.cause?.let { Throwable.of(it) })

    final override fun unwrapThrowable(): KThrowable {
        return unwrapException()
    }

    abstract fun unwrapException(): KException
}