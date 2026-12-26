package io.mgfirefox.`object`.operand.logical

interface LogicalOperand<in OtherT, out ResultT>
// @formatter:off
    where ResultT : LogicalOperand<OtherT, ResultT> { // @formatter:on
    fun performNegation(): ResultT
    fun performConjunction(other: OtherT): ResultT
    fun performDisjunction(other: OtherT): ResultT
    fun performExclusiveDisjunction(other: OtherT): ResultT

    operator fun not(): ResultT {
        return performNegation()
    }

    infix fun and(other: OtherT): ResultT {
        return performConjunction(other)
    }

    infix fun or(other: OtherT): ResultT {
        return performDisjunction(other)
    }

    infix fun xor(other: OtherT): ResultT {
        return performExclusiveDisjunction(other)
    }
}