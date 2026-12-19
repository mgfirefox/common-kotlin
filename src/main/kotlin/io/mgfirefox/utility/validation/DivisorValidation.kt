@file:JvmName("DivisorValidation")

package io.mgfirefox.utility.validation

import io.mgfirefox.exception.arithmetic.DivisionByZeroException

fun <DivisorT> validateDivisor(divisor: DivisorT, u0Divisor: DivisorT) {
    if (divisor == u0Divisor) {
        throw DivisionByZeroException(u0Divisor)
    }
}