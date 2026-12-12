package io.mgfirefox.iterator.collection

import io.mgfirefox.iterator.ReadOnlyIterator

interface ReadOnlyCollectionIterator<out ElementT> : ReadOnlyIterator<ElementT> {
    fun unwrapReadOnlyCollectionIterator(): KCReadOnlyCollectionIterator<ElementT>
}