package io.mgfirefox.`object`.iterable

import io.mgfirefox.collection.iterator.WriteOnlyIterator

interface WriteOnlyIterable<in ElementT> {
    fun getIterator(): WriteOnlyIterator<ElementT>

    fun unwrapWriteOnlyIterable(): KCWriteOnlyIterable<ElementT>
}