package io.mgfirefox.exception

import io.mgfirefox.data.string.utf.Utf16String

sealed interface Throwable {
    val utf16Message: Utf16String
    val innerCause: Throwable?

    fun unwrapThrowable(): KThrowable

    companion object {
        @JvmStatic
        fun of(throwable: KThrowable): Throwable {
            return when (throwable) {
                is Throwable -> throwable

                is KRuntimeException -> UnknownRuntimeException(throwable)
                is KException -> UnknownException(throwable)
                is KError -> UnknownError(throwable)

                else -> UnknownThrowable(throwable)
            }
        }
    }
}