package io.mgfirefox.collection

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.iterator.collection.WriteOnlyCollectionIterator
import io.mgfirefox.`object`.countable.Countable
import io.mgfirefox.`object`.iterable.WriteOnlyIterable

interface WriteOnlyCollection<in ElementT> : WriteOnlyIterable<ElementT>, Countable {
    override fun getIterator(): WriteOnlyCollectionIterator<ElementT>

    fun add(element: ElementT)
    fun remove(element: ElementT): Boolean
    fun clear()

    fun unwrapWriteOnlyCollection(): KCWriteOnlyCollection<ElementT>
}