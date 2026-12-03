package io.mgfirefox.exception

open class Exception(
    final override val message: String, final override val innerCause: Throwable?
) : KException(message, innerCause?.unwrapThrowable()), Throwable {
    final override val cause: KThrowable?
        get() = innerCause?.unwrapThrowable()

    constructor() : this("")

    constructor(message: String) : this(message, null)

    constructor(innerCause: Throwable?) : this("", innerCause)

    constructor(exception: KException) : this(exception.message ?: "",
        exception.cause?.let { Throwable.of(it) })

    override fun unwrapThrowable(): KThrowable {
        return this
    }
}