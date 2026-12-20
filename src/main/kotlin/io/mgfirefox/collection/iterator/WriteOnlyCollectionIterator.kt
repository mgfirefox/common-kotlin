package io.mgfirefox.collection.iterator

import io.mgfirefox.`object`.iterator.WriteOnlyIterator

interface WriteOnlyCollectionIterator<in ElementT> : WriteOnlyIterator<ElementT> {
    fun remove()

    fun unwrapWriteOnlyCollectionIterator(): KCWriteOnlyCollectionIterator<ElementT>
}