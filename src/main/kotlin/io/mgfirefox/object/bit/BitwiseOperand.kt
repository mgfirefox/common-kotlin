package io.mgfirefox.`object`.bit

interface BitwiseOperand<in OtherT, out ResultT>
// @formatter:off
    where ResultT : BitwiseOperand<OtherT, ResultT> { // @formatter:on
    fun not(): ResultT
    infix fun and(other: OtherT): ResultT
    infix fun or(other: OtherT): ResultT
    infix fun xor(other: OtherT): ResultT

    fun inv(): ResultT {
        return not()
    }
}