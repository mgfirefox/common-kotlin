package io.mgfirefox.exception

class UnknownThrowable(private val throwable: KThrowable) :
    KThrowable(throwable.message ?: "", throwable.cause), Throwable {
    override val message: String = super.message ?: ""
    override val innerCause: Throwable? = cause?.let { Throwable.of(it) }

    override fun unwrapThrowable(): KThrowable {
        return throwable
    }
}