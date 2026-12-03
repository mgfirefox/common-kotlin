package io.mgfirefox.exception

open class Error private constructor(
    final override val message: String, final override val innerCause: Throwable?
) : KError(message, innerCause?.unwrapThrowable()), Throwable {
    final override val cause: KThrowable?
        get() = innerCause?.unwrapThrowable()

    constructor() : this("")

    constructor(message: String) : this(message, null)

    constructor(error: KError) : this(error.message ?: "", error.cause?.let { Throwable.of(it) })

    override fun unwrapThrowable(): KThrowable {
        return this
    }
}