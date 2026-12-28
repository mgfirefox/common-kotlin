package io.mgfirefox.`object`.operand.bit

import io.mgfirefox.data.number.Integer32

interface BitShiftOperand<out ResultT>
// @formatter:off
    where ResultT : BitShiftOperand<ResultT> { // @formatter:on
    fun performBitLeftShift(count: Integer32): ResultT
    fun performBitRightShift(count: Integer32): ResultT
    fun performBitUnsignedRightShift(count: Integer32): ResultT

    infix fun shl(count: Integer32): ResultT {
        return performBitLeftShift(count)
    }

    infix fun shr(count: Integer32): ResultT {
        return performBitRightShift(count)
    }

    @Suppress("SpellCheckingInspection")
    infix fun ushr(count: Integer32): ResultT {
        return performBitUnsignedRightShift(count)
    }
}