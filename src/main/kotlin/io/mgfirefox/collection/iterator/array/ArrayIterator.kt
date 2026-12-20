package io.mgfirefox.collection.iterator.array

import io.mgfirefox.`object`.iterator.Iterator

interface ArrayIterator<ElementT> : Iterator<ElementT>, ReadOnlyArrayIterator<ElementT>,
    WriteOnlyArrayIterator<ElementT> {
    fun unwrapArrayIterator(): KCArrayIterator<ElementT>
}