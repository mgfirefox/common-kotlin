package io.mgfirefox.exception

sealed interface Throwable {
    val message: String
    val innerCause: Throwable?

    fun unwrapThrowable(): KThrowable

    companion object {
        @JvmStatic
        fun of(throwable: KThrowable): Throwable {
            return when (throwable) {
                is Throwable -> throwable

                is KRuntimeException -> RuntimeException(throwable)
                is KException -> Exception(throwable)
                is KError -> Error(throwable)

                else -> UnknownThrowable(throwable)
            }
        }
    }
}