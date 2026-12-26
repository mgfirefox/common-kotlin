package io.mgfirefox.`object`.operand.arithmetic

interface Addend<in OtherT, out SumT>
// @formatter:off
    where SumT : Addend<OtherT, SumT> { // @formatter:on
    fun add(other: OtherT): SumT
    fun addP1(): SumT

    operator fun plus(other: OtherT): SumT {
        return add(other)
    }

    operator fun inc(): SumT {
        return addP1()
    }
}