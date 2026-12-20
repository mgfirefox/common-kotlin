package io.mgfirefox.collection.iterator

import io.mgfirefox.`object`.iterator.ReadOnlyIterator

interface ReadOnlyCollectionIterator<out ElementT> : ReadOnlyIterator<ElementT> {
    fun unwrapReadOnlyCollectionIterator(): KCReadOnlyCollectionIterator<ElementT>
}