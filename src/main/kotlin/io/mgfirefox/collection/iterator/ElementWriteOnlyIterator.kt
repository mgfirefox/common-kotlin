package io.mgfirefox.collection.iterator

import io.mgfirefox.data.bool.Boolean

class ElementWriteOnlyIterator<in ElementT>(private val iterator: KCWriteOnlyIterator<ElementT>) :
    WriteOnlyIterator<ElementT> {

    override fun hasNext(): Boolean {
        return Boolean.of(iterator.hasNext())
    }

    override fun advance(): Boolean {
        if (!hasNext() == Boolean.TRUE) {
            return Boolean.FALSE
        }

        iterator.next()

        return Boolean.TRUE
    }

    override fun remove() {
        iterator.remove()
    }

    override fun unwrapWriteOnlyIterator(): KCWriteOnlyIterator<ElementT> {
        return iterator
    }
}