package io.mgfirefox.`object`.bit

import io.mgfirefox.data.number.Integer32

interface BitShiftable<out ResultT>
// @formatter:off
    where ResultT : BitShiftable<ResultT> { // @formatter:on
    fun performBitLeftShift(count: Integer32): ResultT
    fun performBitRightShift(count: Integer32): ResultT
    fun performBitRightUnsignedShift(count: Integer32): ResultT

    infix fun shl(count: Integer32): ResultT {
        return performBitLeftShift(count)
    }

    infix fun shr(count: Integer32): ResultT {
        return performBitRightShift(count)
    }

    infix fun ushr(count: Integer32): ResultT {
        return performBitRightUnsignedShift(count)
    }
}