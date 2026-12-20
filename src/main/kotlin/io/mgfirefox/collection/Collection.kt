package io.mgfirefox.collection

import io.mgfirefox.collection.iterator.CollectionIterator
import io.mgfirefox.`object`.iterable.Iterable

interface Collection<ElementT> : Iterable<ElementT>, ReadOnlyCollection<ElementT>,
    WriteOnlyCollection<ElementT> {
    override fun getIterator(): CollectionIterator<ElementT>

    fun unwrapCollection(): KCCollection<ElementT>
}