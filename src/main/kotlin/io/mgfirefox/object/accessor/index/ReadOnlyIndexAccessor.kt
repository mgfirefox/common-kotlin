package io.mgfirefox.`object`.accessor.index

import io.mgfirefox.data.number.Integer32
import io.mgfirefox.`object`.accessor.ReadOnlyAccessor

interface ReadOnlyIndexAccessor<out ValueT> : ReadOnlyAccessor<Integer32, ValueT> {
    override fun get(@Suppress("PARAMETER_NAME_CHANGED_ON_OVERRIDE") index: Integer32): ValueT
}