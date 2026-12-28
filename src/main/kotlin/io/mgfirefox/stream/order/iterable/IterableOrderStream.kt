package io.mgfirefox.stream.order.iterable

import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.order.OrderStream

interface IterableOrderStream<out ElementT, out StreamT> :
    OrderStream<ReadOnlyIterable<ElementT>, StreamT>
// @formatter:off
    where StreamT : IterableOrderStream<ElementT, StreamT> // @formatter:on