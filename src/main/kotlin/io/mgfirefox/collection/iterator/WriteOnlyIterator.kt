package io.mgfirefox.collection.iterator

import io.mgfirefox.data.bool.Boolean

interface WriteOnlyIterator<in ElementT> {
    fun hasNext(): Boolean

    fun advance(): Boolean

    fun remove()

    fun unwrapWriteOnlyIterator(): KCWriteOnlyIterator<ElementT>
}