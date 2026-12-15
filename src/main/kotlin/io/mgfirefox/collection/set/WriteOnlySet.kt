package io.mgfirefox.collection.set

import io.mgfirefox.collection.WriteOnlyCollection
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.iterator.collection.set.WriteOnlySetIterator

interface WriteOnlySet<in ElementT> : WriteOnlyCollection<ElementT> {
    override fun getIterator(): WriteOnlySetIterator<ElementT>

    fun insert(element: ElementT): Boolean

    fun unwrapWriteOnlySet(): KCWriteOnlySet<ElementT>
}