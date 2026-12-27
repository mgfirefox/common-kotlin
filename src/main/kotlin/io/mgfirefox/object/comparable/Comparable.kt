package io.mgfirefox.`object`.comparable

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32

interface Comparable<in OtherT> : KComparable<OtherT> {
    fun compareWith(other: OtherT): Integer32

    fun unwrapComparable(): KComparable<OtherT>

    override fun compareTo(other: OtherT): KInteger32 {
        return compareWith(other).unwrapInteger32()
    }

    infix fun eql(other: OtherT): Boolean {
        return this.compareWith(other).isEqualTo(Integer32.U0)
    }

    @Suppress("SpellCheckingInspection")
    infix fun neql(other: OtherT): Boolean {
        return !eql(other)
    }
}