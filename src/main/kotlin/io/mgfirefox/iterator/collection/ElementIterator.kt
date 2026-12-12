package io.mgfirefox.iterator.collection

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.iterator.KCIterator
import io.mgfirefox.iterator.KCReadOnlyIterator
import io.mgfirefox.iterator.KCWriteOnlyIterator

class ElementIterator<ElementT>(private val iterator: KCCollectionIterator<ElementT>) :
    CollectionIterator<ElementT> {
    override fun hasNext(): Boolean {
        return Boolean.of(iterator.hasNext())
    }

    override fun getNext(): ElementT {
        return iterator.next()
    }

    override fun moveToNext() {
        getNext()
    }

    override fun remove() {
        iterator.remove()
    }

    override fun unwrapReadOnlyIterator(): KCReadOnlyIterator<ElementT> {
        return unwrapIterator()
    }

    override fun unwrapWriteOnlyIterator(): KCWriteOnlyIterator<ElementT> {
        return unwrapIterator()
    }

    override fun unwrapIterator(): KCIterator<ElementT> {
        return unwrapCollectionIterator()
    }

    override fun unwrapReadOnlyCollectionIterator(): KCReadOnlyCollectionIterator<ElementT> {
        return unwrapCollectionIterator()
    }

    override fun unwrapWriteOnlyCollectionIterator(): KCWriteOnlyCollectionIterator<ElementT> {
        return unwrapCollectionIterator()
    }

    override fun unwrapCollectionIterator(): KCCollectionIterator<ElementT> {
        return iterator
    }
}