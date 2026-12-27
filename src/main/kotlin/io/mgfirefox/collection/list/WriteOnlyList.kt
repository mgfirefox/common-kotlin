package io.mgfirefox.collection.list

import io.mgfirefox.collection.WriteOnlyCollection
import io.mgfirefox.collection.iterator.list.WriteOnlyListIterator
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.`object`.accessor.index.WriteOnlyIndexAccessor

interface WriteOnlyList<ElementT> : WriteOnlyCollection<ElementT>,
    WriteOnlyIndexAccessor<ElementT> {
    override fun set(
        index: Integer32, @Suppress("PARAMETER_NAME_CHANGED_ON_OVERRIDE") element: ElementT
    )

    override fun getIterator(): WriteOnlyListIterator<ElementT>
    fun getIterator(index: Integer32): WriteOnlyListIterator<ElementT>

    fun insertAt(index: Integer32, element: ElementT)
    fun removeAt(index: Integer32): ElementT

    fun unwrapWriteOnlyList(): KCWriteOnlyList<ElementT>
}