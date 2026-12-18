package io.mgfirefox.`object`.arithmetic

interface Multiplicand<in MultiplierT, out ProductT>
// @formatter:off
    where ProductT : Multiplicand<MultiplierT, ProductT> { // @formatter:on
    operator fun times(multiplier: MultiplierT): ProductT
    fun timesP1(): ProductT
    fun timesM1(): ProductT

    operator fun unaryPlus(): ProductT {
        return timesP1()
    }

    operator fun unaryMinus(): ProductT {
        return timesM1()
    }
}