package io.mgfirefox.exception

open class RuntimeException private constructor(
    final override val message: String, final override val innerCause: Throwable?
) : KRuntimeException(message, innerCause?.unwrapThrowable()), Throwable {
    final override val cause: KThrowable?
        get() = innerCause?.unwrapThrowable()

    constructor() : this("")

    constructor(message: String) : this(message, null)

    constructor(runtimeException: KRuntimeException) : this(runtimeException.message ?: "",
        runtimeException.cause?.let { Throwable.of(it) })

    override fun unwrapThrowable(): KThrowable {
        return this
    }
}