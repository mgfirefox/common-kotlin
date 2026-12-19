package io.mgfirefox.`object`.bit

import io.mgfirefox.data.number.Integer32

interface BitShiftable<out ResultT>
// @formatter:off
    where ResultT : BitShiftable<ResultT> { // @formatter:on
    fun shiftLeftward(count: Integer32): ResultT
    fun shiftRightward(count: Integer32): ResultT
    fun shiftRightwardUnsigned(count: Integer32): ResultT

    infix fun shl(count: Integer32): ResultT {
        return shiftLeftward(count)
    }

    infix fun shr(count: Integer32): ResultT {
        return shiftRightward(count)
    }

    infix fun ushr(count: Integer32): ResultT {
        return shiftRightwardUnsigned(count)
    }
}