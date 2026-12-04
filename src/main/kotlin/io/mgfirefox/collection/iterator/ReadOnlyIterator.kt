package io.mgfirefox.collection.iterator

import io.mgfirefox.data.bool.Boolean

interface ReadOnlyIterator<out ElementT> {
    fun hasNext(): Boolean
    fun getNext(): ElementT

    fun unwrapReadOnlyIterator(): KCReadOnlyIterator<ElementT>
}