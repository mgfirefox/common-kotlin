package io.mgfirefox.`object`.accessor.index

import io.mgfirefox.data.number.Integer32
import io.mgfirefox.`object`.accessor.key.WriteOnlyKeyAccessor

interface WriteOnlyIndexAccessor<in ElementT> : WriteOnlyKeyAccessor<Integer32, ElementT> {
    override fun set(
        @Suppress("PARAMETER_NAME_CHANGED_ON_OVERRIDE") index: Integer32, element: ElementT
    )
}