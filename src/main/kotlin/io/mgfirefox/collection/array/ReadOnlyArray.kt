package io.mgfirefox.collection.array

import io.mgfirefox.collection.ReadOnlyCollection
import io.mgfirefox.collection.iterator.array.ReadOnlyArrayIterator
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.optional.Optional
import io.mgfirefox.`object`.accessor.index.ReadOnlyIndexAccessor

interface ReadOnlyArray<out ElementT> : ReadOnlyCollection<ElementT>,
    ReadOnlyIndexAccessor<ElementT> {
    override fun getIterator(): ReadOnlyArrayIterator<ElementT>
    fun getIterator(index: Integer32): ReadOnlyArrayIterator<ElementT>

    fun getIndexOf(element: @UnsafeVariance ElementT): Optional<Integer32>
    fun getLastIndexOf(element: @UnsafeVariance ElementT): Optional<Integer32>

    fun unwrapReadOnlyArray(): KCReadOnlyArray<ElementT>
}