package io.mgfirefox.collection.iterator

import io.mgfirefox.data.bool.Boolean

class ElementWriteOnlyIterator<in ElementT>(private val iterator: KCWriteOnlyIterator<ElementT>) :
    WriteOnlyIterator<ElementT> {
    override fun hasNext(): Boolean {
        return Boolean.of(iterator.hasNext())
    }

    override fun moveToNext() {
        iterator.next()
    }

    override fun remove() {
        iterator.remove()
    }

    override fun unwrapWriteOnlyIterator(): KCWriteOnlyIterator<ElementT> {
        return iterator
    }
}