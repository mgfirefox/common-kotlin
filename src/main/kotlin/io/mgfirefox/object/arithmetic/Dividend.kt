package io.mgfirefox.`object`.arithmetic

import io.mgfirefox.data.pair.Pair
import io.mgfirefox.exception.arithmetic.DivisionByZeroException

interface Dividend<in DivisorT, out QuotientT, out RemainderT>
// @formatter:off
    where QuotientT : Dividend<DivisorT, QuotientT, RemainderT>,
          RemainderT : Dividend<DivisorT, QuotientT, RemainderT> { // @formatter:on
    fun over(divisor: DivisorT): QuotientT
    fun getDivisionRemainder(divisor: DivisorT): RemainderT

    fun divideWithRemainderBy(divisor: DivisorT): Pair<QuotientT, RemainderT> {
        val pair = Pair(over(divisor), getDivisionRemainder(divisor))

        return pair
    }

    operator fun div(divisor: DivisorT): QuotientT {
        try {
            return over(divisor)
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