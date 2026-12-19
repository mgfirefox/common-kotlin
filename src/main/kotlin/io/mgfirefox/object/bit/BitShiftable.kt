package io.mgfirefox.`object`.bit

import io.mgfirefox.data.number.Integer32

interface BitShiftable<out ResultT>
// @formatter:off
    where ResultT : BitShiftable<ResultT> { // @formatter:on
    infix fun leftShift(count: Integer32): ResultT
    infix fun rightShift(count: Integer32): ResultT
    infix fun rightUnsignedShift(count: Integer32): ResultT

    infix fun shl(count: Integer32): ResultT {
        return leftShift(count)
    }

    infix fun shr(count: Integer32): ResultT {
        return rightShift(count)
    }

    infix fun ushr(count: Integer32): ResultT {
        return rightUnsignedShift(count)
    }
}