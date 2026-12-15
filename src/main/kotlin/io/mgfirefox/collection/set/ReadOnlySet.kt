package io.mgfirefox.collection.set

import io.mgfirefox.collection.ReadOnlyCollection
import io.mgfirefox.iterator.collection.set.ReadOnlySetIterator

interface ReadOnlySet<out ElementT> : ReadOnlyCollection<ElementT> {
    override fun getIterator(): ReadOnlySetIterator<ElementT>

    fun unwrapReadOnlySet(): KCReadOnlySet<ElementT>
}