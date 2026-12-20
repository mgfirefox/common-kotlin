package io.mgfirefox.exception.arithmetic

import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.KRuntimeException
import io.mgfirefox.exception.KThrowable

class DivisionByZeroException(val zeroDivisor: Any?) :
    ArithmeticException(Utf16String.of("Division by $zeroDivisor is not defined")) {
    override fun unwrapThrowable(): KThrowable {
        return unwrapRuntimeException()
    }

    override fun unwrapRuntimeException(): KRuntimeException {
        return unwrapArithmeticException()
    }

    override fun unwrapArithmeticException(): KArithmeticException {
        return unwrapDivisionByZeroException()
    }

    fun unwrapDivisionByZeroException(): KDivisionByZeroException {
        return KDivisionByZeroException(utf16Message.unwrapUtf16String())
    }
}