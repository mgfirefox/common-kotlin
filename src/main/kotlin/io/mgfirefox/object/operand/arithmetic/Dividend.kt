package io.mgfirefox.`object`.operand.arithmetic

import io.mgfirefox.data.pair.Pair
import io.mgfirefox.data.pair.with

interface Dividend<in DivisorT, out QuotientT, out RemainderT>
// @formatter:off
    where QuotientT : Dividend<DivisorT, QuotientT, RemainderT>,
          RemainderT : Dividend<DivisorT, QuotientT, RemainderT> { // @formatter:on
    fun divideBy(divisor: DivisorT): QuotientT
    fun getDivisionRemainder(divisor: DivisorT): RemainderT

    operator fun div(divisor: DivisorT): QuotientT {
        return divideBy(divisor)
    }

    operator fun rem(divisor: DivisorT): RemainderT {
        return getDivisionRemainder(divisor)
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
    val remainder: RemainderT = this % divisor

    return quotient with remainder
}