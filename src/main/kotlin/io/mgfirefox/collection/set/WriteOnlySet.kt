package io.mgfirefox.collection.set

import io.mgfirefox.collection.WriteOnlyCollection
import io.mgfirefox.data.bool.Boolean

interface WriteOnlySet<in ElementT> : WriteOnlyCollection<ElementT> {
    fun insert(element: ElementT): Boolean

    fun unwrapWriteOnlySet(): KCWriteOnlySet<ElementT>
}