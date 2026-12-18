package io.mgfirefox.exception.arithmetic

import io.mgfirefox.data.string.utf.Utf16String

class DivisionByZeroException(val zeroDivisor: Any?) :
    ArithmeticException(Utf16String.of("Division by $zeroDivisor is not defined")) {
    override fun unwrapArithmeticException(): KArithmeticException {
        return unwrapDivisionByZeroException()
    }

    fun unwrapDivisionByZeroException(): KDivisionByZeroException {
        return KDivisionByZeroException(utf16Message.unwrapUtf16String())
    }
}