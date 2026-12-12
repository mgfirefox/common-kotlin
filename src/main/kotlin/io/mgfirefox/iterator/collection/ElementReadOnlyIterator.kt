package io.mgfirefox.iterator.collection

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.iterator.KCReadOnlyIterator

class ElementReadOnlyIterator<out ElementT>(private val iterator: KCReadOnlyIterator<ElementT>) :
    ReadOnlyCollectionIterator<ElementT> {
    override fun hasNext(): Boolean {
        return Boolean.of(iterator.hasNext())
    }

    override fun getNext(): ElementT {
        return iterator.next()
    }

    override fun unwrapReadOnlyIterator(): KCReadOnlyIterator<ElementT> {
        return unwrapReadOnlyCollectionIterator()
    }

    override fun unwrapReadOnlyCollectionIterator(): KCReadOnlyCollectionIterator<ElementT> {
        return iterator
    }
}