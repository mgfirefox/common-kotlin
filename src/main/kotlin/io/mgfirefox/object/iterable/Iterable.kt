package io.mgfirefox.`object`.iterable

import io.mgfirefox.iterator.Iterator
import io.mgfirefox.iterator.KCIterator

interface Iterable<ElementT> : KCIterable<ElementT>, ReadOnlyIterable<ElementT>,
    WriteOnlyIterable<ElementT> {
    override fun getIterator(): Iterator<ElementT>

    override fun iterator(): KCIterator<ElementT> {
        return getIterator().unwrapIterator()
    }
}