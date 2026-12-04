package io.mgfirefox.`object`.accessor.index

import io.mgfirefox.data.number.Integer32
import io.mgfirefox.`object`.accessor.key.ReadOnlyKeyAccessor

interface ReadOnlyIndexAccessor<out ElementT> : ReadOnlyKeyAccessor<Integer32, ElementT> {
    override fun get(@Suppress("PARAMETER_NAME_CHANGED_ON_OVERRIDE") index: Integer32): ElementT
}