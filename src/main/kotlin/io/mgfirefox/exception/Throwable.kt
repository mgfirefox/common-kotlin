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

                is KRuntimeException -> RuntimeException(throwable)
                is KException -> Exception(throwable)
                is KError -> Error(throwable)

                else -> UnknownThrowable(throwable)
            }
        }
    }
}