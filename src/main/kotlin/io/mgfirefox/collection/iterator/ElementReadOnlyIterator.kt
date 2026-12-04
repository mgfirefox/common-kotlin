package io.mgfirefox.collection.iterator

import io.mgfirefox.data.bool.Boolean

class ElementReadOnlyIterator<out ElementT>(private val iterator: KCReadOnlyIterator<ElementT>) :
    ReadOnlyIterator<ElementT> {
    override fun hasNext(): Boolean {
        return Boolean.of(iterator.hasNext())
    }

    override fun getNext(): ElementT {
        return iterator.next()
    }

    override fun unwrapReadOnlyIterator(): KCReadOnlyIterator<ElementT> {
        return iterator
    }
}