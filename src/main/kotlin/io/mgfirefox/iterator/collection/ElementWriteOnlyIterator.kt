package io.mgfirefox.iterator.collection

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.iterator.KCWriteOnlyIterator

class ElementWriteOnlyIterator<in ElementT>(private val iterator: KCWriteOnlyIterator<ElementT>) :
    WriteOnlyCollectionIterator<ElementT> {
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