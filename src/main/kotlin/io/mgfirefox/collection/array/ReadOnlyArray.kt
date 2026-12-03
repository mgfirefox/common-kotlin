package io.mgfirefox.collection.array

import io.mgfirefox.collection.ReadOnlyCollection
import io.mgfirefox.data.optional.Optional
import io.mgfirefox.`object`.accessor.index.ReadOnlyIndexAccessor

interface ReadOnlyArray<out ElementT> : ReadOnlyCollection<ElementT>,
    ReadOnlyIndexAccessor<ElementT> {
    fun getIndexOf(element: @UnsafeVariance ElementT): Optional<Int>
    fun getLastIndexOf(element: @UnsafeVariance ElementT): Optional<Int>

    fun unwrapReadOnlyArray(): KReadOnlyArray<ElementT>
}