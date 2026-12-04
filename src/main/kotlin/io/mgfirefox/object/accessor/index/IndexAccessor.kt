package io.mgfirefox.`object`.accessor.index

import io.mgfirefox.data.number.Integer32
import io.mgfirefox.`object`.accessor.key.KeyAccessor

interface IndexAccessor<ElementT> : KeyAccessor<Integer32, ElementT>,
    ReadOnlyIndexAccessor<ElementT>, WriteOnlyIndexAccessor<ElementT> {
    override fun get(@Suppress("PARAMETER_NAME_CHANGED_ON_OVERRIDE") index: Integer32): ElementT
    override fun set(
        @Suppress("PARAMETER_NAME_CHANGED_ON_OVERRIDE") index: Integer32, element: ElementT
    )
}