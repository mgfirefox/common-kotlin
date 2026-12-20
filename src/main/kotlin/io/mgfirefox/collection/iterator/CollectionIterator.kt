package io.mgfirefox.collection.iterator

import io.mgfirefox.`object`.iterator.Iterator

interface CollectionIterator<ElementT> : Iterator<ElementT>, ReadOnlyCollectionIterator<ElementT>,
    WriteOnlyCollectionIterator<ElementT> {
    fun unwrapCollectionIterator(): KCCollectionIterator<ElementT>
}