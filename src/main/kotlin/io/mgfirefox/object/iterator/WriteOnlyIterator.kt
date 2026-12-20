package io.mgfirefox.`object`.iterator

import io.mgfirefox.data.bool.Boolean

interface WriteOnlyIterator<in ElementT> {
    fun hasNext(): Boolean
    fun moveToNext()

    fun unwrapWriteOnlyIterator(): KCWriteOnlyIterator<ElementT>
}