package io.mgfirefox.exception

import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String

abstract class Error(
    final override val utf16Message: Utf16String, final override val innerCause: Throwable?
) : KError(), Throwable {
    final override val message: KUtf16String
        get() = utf16Message.unwrapUtf16String()
    final override val cause: KThrowable?
        get() = innerCause?.unwrapThrowable()

    constructor(utf16Message: Utf16String) : this(utf16Message, null)

    constructor(error: KError) : this(Utf16String.of(error.message ?: ""),
        error.cause?.let { Throwable.of(it) })

    final override fun unwrapThrowable(): KThrowable {
        return unwrapError()
    }

    abstract fun unwrapError(): KError
}