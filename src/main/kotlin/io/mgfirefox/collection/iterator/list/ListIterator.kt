package io.mgfirefox.collection.iterator.list

import io.mgfirefox.collection.iterator.CollectionIterator

interface ListIterator<ElementT> : CollectionIterator<ElementT>, ReadOnlyListIterator<ElementT>,
    WriteOnlyListIterator<ElementT> {
    fun unwrapListIterator(): KCListIterator<ElementT>
}