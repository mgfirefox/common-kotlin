package io.mgfirefox.iterator.collection.array

import io.mgfirefox.iterator.Iterator

interface ArrayIterator<ElementT> : Iterator<ElementT>, ReadOnlyArrayIterator<ElementT>,
    WriteOnlyArrayIterator<ElementT> {
    fun unwrapArrayIterator(): KCArrayIterator<ElementT>
}