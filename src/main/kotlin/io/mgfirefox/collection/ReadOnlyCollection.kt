package io.mgfirefox.collection

import io.mgfirefox.iterator.collection.ReadOnlyCollectionIterator
import io.mgfirefox.`object`.container.Container
import io.mgfirefox.`object`.convertible.string.utf.Utf16StringConvertible
import io.mgfirefox.`object`.countable.Countable
import io.mgfirefox.`object`.equatable.Equatable
import io.mgfirefox.`object`.iterable.ReadOnlyIterable

interface ReadOnlyCollection<out ElementT> : ReadOnlyIterable<ElementT>, Countable, Equatable,
    Container<ElementT>, Utf16StringConvertible {
    override fun getIterator(): ReadOnlyCollectionIterator<ElementT>

    fun unwrapReadOnlyCollection(): KCReadOnlyCollection<ElementT>
}