package io.mgfirefox.`object`.iterable

import io.mgfirefox.`object`.iterator.WriteOnlyIterator

interface WriteOnlyIterable<in ElementT> {
    fun getIterator(): WriteOnlyIterator<ElementT>

    fun unwrapWriteOnlyIterable(): KCWriteOnlyIterable<ElementT>
}