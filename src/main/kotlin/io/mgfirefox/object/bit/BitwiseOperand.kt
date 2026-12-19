package io.mgfirefox.`object`.bit

interface BitwiseOperand<in OtherT, out ResultT>
// @formatter:off
    where ResultT : BitwiseOperand<OtherT, ResultT> { // @formatter:on
    fun negate(): ResultT
    fun performAnd(other: OtherT): ResultT
    fun performOr(other: OtherT): ResultT
    fun performExclusiveOr(other: OtherT): ResultT

    fun inv(): ResultT {
        return negate()
    }

    infix fun and(other: OtherT): ResultT {
        return performAnd(other)
    }

    infix fun or(other: OtherT): ResultT {
        return performOr(other)
    }

    infix fun xor(other: OtherT): ResultT {
        return performExclusiveOr(other)
    }
}