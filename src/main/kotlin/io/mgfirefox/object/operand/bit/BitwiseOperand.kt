package io.mgfirefox.`object`.operand.bit

interface BitwiseOperand<in OtherT, out ResultT>
// @formatter:off
    where ResultT : BitwiseOperand<OtherT, ResultT> { // @formatter:on
    fun performBitNegation(): ResultT
    fun performBitConjunction(other: OtherT): ResultT
    fun performBitDisjunction(other: OtherT): ResultT
    fun performBitExclusiveDisjunction(other: OtherT): ResultT

    fun inv(): ResultT {
        return performBitNegation()
    }

    infix fun and(other: OtherT): ResultT {
        return performBitConjunction(other)
    }

    infix fun or(other: OtherT): ResultT {
        return performBitDisjunction(other)
    }

    infix fun xor(other: OtherT): ResultT {
        return performBitExclusiveDisjunction(other)
    }
}