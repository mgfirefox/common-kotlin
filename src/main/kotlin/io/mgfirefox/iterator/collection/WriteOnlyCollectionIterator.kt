package io.mgfirefox.iterator.collection

import io.mgfirefox.iterator.WriteOnlyIterator

interface WriteOnlyCollectionIterator<in ElementT> : WriteOnlyIterator<ElementT> {
    fun remove()

    fun unwrapWriteOnlyCollectionIterator(): KCWriteOnlyCollectionIterator<ElementT>
}