@file:JvmName("DivisorValidation")

package io.mgfirefox.utility.validation

import io.mgfirefox.exception.arithmetic.DivisionByZeroException

fun <DivisorT> validateDivisor(divisor: DivisorT, p0Divisor: DivisorT, m0Divisor: DivisorT) {
    if (divisor == p0Divisor) {
        throw DivisionByZeroException(p0Divisor)
    }
    if (divisor == m0Divisor) {
        throw DivisionByZeroException(m0Divisor)
    }
}