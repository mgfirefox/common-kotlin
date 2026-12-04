package io.mgfirefox.collection

import io.mgfirefox.collection.iterable.WriteOnlyIterable
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.`object`.countable.Countable

interface WriteOnlyCollection<in ElementT> : WriteOnlyIterable<ElementT>, Countable {
    fun add(element: ElementT)
    fun remove(element: ElementT): Boolean
    fun clear()

    fun unwrapWriteOnlyCollection(): KCWriteOnlyCollection<ElementT>
}