package io.mgfirefox.exception

import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String

open class RuntimeException(
    final override val utf16Message: Utf16String, final override val innerCause: Throwable?
) : KRuntimeException(utf16Message.unwrapUtf16String(), innerCause?.unwrapThrowable()), Throwable {
    final override val message: KUtf16String
        get() = utf16Message.unwrapUtf16String()
    final override val cause: KThrowable?
        get() = innerCause?.unwrapThrowable()

    constructor() : this(Utf16String.EMPTY)

    constructor(utf16Message: Utf16String) : this(utf16Message, null)

    constructor(innerCause: Throwable?) : this(Utf16String.EMPTY, innerCause)

    constructor(runtimeException: KRuntimeException) : this(
        Utf16String.of(runtimeException.message ?: ""),
        runtimeException.cause?.let { Throwable.of(it) })

    override fun unwrapThrowable(): KThrowable {
        return this
    }
}