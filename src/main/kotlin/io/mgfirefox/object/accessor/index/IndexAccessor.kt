package io.mgfirefox.`object`.accessor.index

import io.mgfirefox.data.number.Integer32
import io.mgfirefox.`object`.accessor.Accessor

interface IndexAccessor<ValueT> : Accessor<Integer32, ValueT>, ReadOnlyIndexAccessor<ValueT>,
    WriteOnlyIndexAccessor<ValueT> {
    override fun get(@Suppress("PARAMETER_NAME_CHANGED_ON_OVERRIDE") index: Integer32): ValueT
    override fun set(
        @Suppress("PARAMETER_NAME_CHANGED_ON_OVERRIDE") index: Integer32, value: ValueT
    )
}