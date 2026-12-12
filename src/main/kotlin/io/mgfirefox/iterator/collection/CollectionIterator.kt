package io.mgfirefox.iterator.collection

import io.mgfirefox.iterator.Iterator

interface CollectionIterator<ElementT> : Iterator<ElementT>, ReadOnlyCollectionIterator<ElementT>,
    WriteOnlyCollectionIterator<ElementT> {
    fun unwrapCollectionIterator(): KCCollectionIterator<ElementT>
}