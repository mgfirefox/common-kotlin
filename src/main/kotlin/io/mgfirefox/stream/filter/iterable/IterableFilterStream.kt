package io.mgfirefox.stream.filter.iterable

import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.filter.FilterStream

interface IterableFilterStream<out ElementT, out StreamT> :
    FilterStream<ReadOnlyIterable<ElementT>, StreamT>
// @formatter:off
    where StreamT : IterableFilterStream<ElementT, StreamT> // @formatter:on