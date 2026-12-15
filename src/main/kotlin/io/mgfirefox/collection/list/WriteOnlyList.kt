package io.mgfirefox.collection.list

import io.mgfirefox.collection.WriteOnlyCollection
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.iterator.collection.list.WriteOnlyListIterator
import io.mgfirefox.`object`.accessor.index.WriteOnlyIndexAccessor

interface WriteOnlyList<ElementT> : WriteOnlyCollection<ElementT>,
    WriteOnlyIndexAccessor<ElementT> {
    override fun getIterator(): WriteOnlyListIterator<ElementT>

    fun insertAt(index: Integer32, element: ElementT)
    fun removeAt(index: Integer32): ElementT

    fun unwrapWriteOnlyList(): KCWriteOnlyList<ElementT>
}