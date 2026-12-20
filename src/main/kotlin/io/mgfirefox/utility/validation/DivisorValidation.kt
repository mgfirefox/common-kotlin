@file:JvmName("DivisorValidation")

package io.mgfirefox.utility.validation

import io.mgfirefox.exception.arithmetic.DivisionByZeroException

fun <DivisorT> validateDivisor(divisor: DivisorT, zeroDivisor: DivisorT) {
    if (divisor == zeroDivisor) {
        throw DivisionByZeroException(zeroDivisor)
    }
}