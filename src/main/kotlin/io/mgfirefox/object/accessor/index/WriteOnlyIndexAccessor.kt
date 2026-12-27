package io.mgfirefox.`object`.accessor.index

import io.mgfirefox.data.number.Integer32
import io.mgfirefox.`object`.accessor.WriteOnlyAccessor

interface WriteOnlyIndexAccessor<in ValueT> : WriteOnlyAccessor<Integer32, ValueT> {
    override fun set(
        @Suppress("PARAMETER_NAME_CHANGED_ON_OVERRIDE") index: Integer32, value: ValueT
    )
}