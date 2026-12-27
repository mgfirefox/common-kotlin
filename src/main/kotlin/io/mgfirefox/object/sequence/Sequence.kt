package io.mgfirefox.`object`.sequence

import io.mgfirefox.`object`.iterable.ReadOnlyIterable

interface Sequence<out ElementT> : ReadOnlyIterable<ElementT> {
    fun unwrapSequence(): KSSequence<ElementT>
}