package io.mgfirefox.`object`.arithmetic

interface Addend<OtherT, SumT>
// @formatter:off
    where SumT : Addend<OtherT, SumT> { // @formatter:on
    operator fun plus(other: OtherT): SumT
    fun plus1(): SumT

    operator fun inc(): SumT {
        return plus1()
    }
}