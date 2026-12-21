package io.mgfirefox.`object`.iterator

import io.mgfirefox.data.bool.Boolean

interface ReadOnlyIterator<out ElementT> {
    val hasNext: Boolean

    fun getNext(): ElementT

    fun unwrapReadOnlyIterator(): KCReadOnlyIterator<ElementT>
}