package io.mgfirefox.`object`.operand.arithmetic

interface Multiplicand<in MultiplierT, out ProductT>
// @formatter:off
    where ProductT : Multiplicand<MultiplierT, ProductT> { // @formatter:on
    fun multiplyBy(multiplier: MultiplierT): ProductT
    fun multiplyByM1(): ProductT
    fun multiplyByU0(): ProductT
    fun multiplyByP1(): ProductT

    operator fun times(multiplier: MultiplierT): ProductT {
        return multiplyBy(multiplier)
    }

    operator fun unaryPlus(): ProductT {
        return multiplyByP1()
    }

    operator fun unaryMinus(): ProductT {
        return multiplyByM1()
    }
}