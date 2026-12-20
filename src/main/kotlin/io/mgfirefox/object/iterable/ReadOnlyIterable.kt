package io.mgfirefox.`object`.iterable

import io.mgfirefox.`object`.iterator.KCReadOnlyIterator
import io.mgfirefox.`object`.iterator.ReadOnlyIterator

interface ReadOnlyIterable<out ElementT> : KCReadOnlyIterable<ElementT> {
    fun getIterator(): ReadOnlyIterator<ElementT>

    fun unwrapReadOnlyIterable(): KCReadOnlyIterable<ElementT>

    override fun iterator(): KCReadOnlyIterator<ElementT> {
        return getIterator().unwrapReadOnlyIterator()
    }
}