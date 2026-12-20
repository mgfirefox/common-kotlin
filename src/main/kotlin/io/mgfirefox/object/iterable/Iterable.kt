package io.mgfirefox.`object`.iterable

import io.mgfirefox.`object`.iterator.Iterator

interface Iterable<ElementT> : ReadOnlyIterable<ElementT>, WriteOnlyIterable<ElementT> {
    override fun getIterator(): Iterator<ElementT>

    fun unwrapIterable(): KCIterable<ElementT>
}