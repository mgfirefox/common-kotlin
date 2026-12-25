package io.mgfirefox.collection.list

import io.mgfirefox.collection.ReadOnlyCollection
import io.mgfirefox.collection.iterator.list.ReadOnlyListIterator
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.optional.Optional
import io.mgfirefox.`object`.accessor.index.ReadOnlyIndexAccessor

interface ReadOnlyList<out ElementT> : ReadOnlyCollection<ElementT>,
    ReadOnlyIndexAccessor<ElementT> {
    override fun getIterator(): ReadOnlyListIterator<ElementT>
    fun getIterator(index: Integer32): ReadOnlyListIterator<ElementT>

    fun getIndexOf(element: @UnsafeVariance ElementT): Optional<Integer32>
    fun getLastIndexOf(element: @UnsafeVariance ElementT): Optional<Integer32>

    fun unwrapReadOnlyList(): KCReadOnlyList<ElementT>
}