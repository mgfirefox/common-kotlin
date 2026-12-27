package io.mgfirefox.collection.array

import io.mgfirefox.collection.iterator.array.WriteOnlyArrayIterator
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.`object`.accessor.index.WriteOnlyIndexAccessor
import io.mgfirefox.`object`.countable.Countable
import io.mgfirefox.`object`.iterable.WriteOnlyIterable

interface WriteOnlyArray<in ElementT> : WriteOnlyIterable<ElementT>, Countable,
    WriteOnlyIndexAccessor<ElementT> {
    override fun set(
        index: Integer32, @Suppress("PARAMETER_NAME_CHANGED_ON_OVERRIDE") element: ElementT
    )

    override fun getIterator(): WriteOnlyArrayIterator<ElementT>
    fun getIterator(index: Integer32): WriteOnlyArrayIterator<ElementT>

    fun unwrapWriteOnlyArray(): KCWriteOnlyArray<ElementT>
}