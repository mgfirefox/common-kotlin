package io.mgfirefox.collection.iterator

import io.mgfirefox.data.bool.Boolean

class ElementIterator<ElementT>(private val iterator: KCIterator<ElementT>) : Iterator<ElementT> {
    override fun hasNext(): Boolean {
        return Boolean.of(iterator.hasNext())
    }

    override fun getNext(): ElementT {
        return iterator.next()
    }

    override fun advance(): Boolean {
        if (!hasNext() == Boolean.TRUE) {
            return Boolean.FALSE
        }

        getNext()

        return Boolean.TRUE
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
        return iterator
    }
}