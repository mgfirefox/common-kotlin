package io.mgfirefox.collection.array

import io.mgfirefox.iterator.collection.array.WriteOnlyArrayIterator
import io.mgfirefox.`object`.accessor.index.WriteOnlyIndexAccessor
import io.mgfirefox.`object`.countable.Countable
import io.mgfirefox.`object`.iterable.WriteOnlyIterable

interface WriteOnlyArray<in ElementT> : WriteOnlyIterable<ElementT>, Countable,
    WriteOnlyIndexAccessor<ElementT> {
    override fun getIterator(): WriteOnlyArrayIterator<ElementT>

    fun unwrapWriteOnlyArray(): KCWriteOnlyArray<ElementT>
}