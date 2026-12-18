package io.mgfirefox.`object`.arithmetic

interface Addend<in OtherT, out SumT>
// @formatter:off
    where SumT : Addend<OtherT, SumT> { // @formatter:on
    operator fun plus(other: OtherT): SumT
    fun plus1(): SumT

    operator fun inc(): SumT {
        return plus1()
    }
}