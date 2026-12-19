package io.mgfirefox.`object`.arithmetic

import io.mgfirefox.data.pair.Pair
import io.mgfirefox.data.pair.with
import io.mgfirefox.exception.arithmetic.DivisionByZeroException

interface Dividend<in DivisorT, out QuotientT, out RemainderT>
// @formatter:off
    where QuotientT : Dividend<DivisorT, QuotientT, RemainderT>,
          RemainderT : Dividend<DivisorT, QuotientT, RemainderT> { // @formatter:on
    fun divideBy(divisor: DivisorT): QuotientT
    fun getDivisionRemainder(divisor: DivisorT): RemainderT

    operator fun div(divisor: DivisorT): QuotientT {
        try {
            return divideBy(divisor)
        } catch (e: DivisionByZeroException) {
            throw e.unwrapDivisionByZeroException()
        }
    }

    operator fun rem(divisor: DivisorT): RemainderT {
        try {
            return getDivisionRemainder(divisor)
        } catch (e: DivisionByZeroException) {
            throw e.unwrapDivisionByZeroException()
        }
    }
}

fun <DividendT, DivisorT, QuotientT, RemainderT> DividendT.divideWithRemainderBy(
    divisor: DivisorT
): Pair<QuotientT, RemainderT>
// @formatter:off
    where DividendT : Dividend<DivisorT, QuotientT, RemainderT>,
          QuotientT : Dividend<DivisorT, QuotientT, RemainderT>,
          RemainderT : Dividend<DivisorT, QuotientT, RemainderT> { // @formatter:on
    val quotient: QuotientT = this / divisor
    val remainder: RemainderT = this.getDivisionRemainder(divisor)

    return quotient with remainder
}