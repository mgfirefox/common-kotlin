package io.mgfirefox.stream.order.element

import io.mgfirefox.`object`.comparator.WriteOnlyComparator
import io.mgfirefox.stream.order.OrderStream

interface ElementOrderStream<ElementT, out StreamT> : OrderStream<ElementT, StreamT>
// @formatter:off
    where StreamT : ElementOrderStream<ElementT, StreamT> { // @formatter:on
    fun sortWith(comparator: WriteOnlyComparator<ElementT>): StreamT
}