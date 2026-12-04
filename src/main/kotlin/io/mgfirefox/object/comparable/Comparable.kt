package io.mgfirefox.`object`.comparable

import io.mgfirefox.data.number.Integer32

interface Comparable<in OtherT> : KComparable<OtherT> {
    fun compareWith(other: OtherT): Integer32

    override fun compareTo(other: OtherT): Int {
        return compareWith(other).unwrapInteger32()
    }
}