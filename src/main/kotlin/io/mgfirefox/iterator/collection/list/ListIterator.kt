package io.mgfirefox.iterator.collection.list

import io.mgfirefox.iterator.collection.CollectionIterator

interface ListIterator<ElementT> : CollectionIterator<ElementT>, ReadOnlyListIterator<ElementT>,
    WriteOnlyListIterator<ElementT> {
    fun unwrapListIterator(): KCListIterator<ElementT>
}