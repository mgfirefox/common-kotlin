package io.mgfirefox.`object`.equatable

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32

interface Equatable {
    fun isEqualTo(other: Any?): Boolean
    fun getHashCode(): Integer32

    override fun equals(other: Any?): KBoolean
    override fun hashCode(): KInteger32
}