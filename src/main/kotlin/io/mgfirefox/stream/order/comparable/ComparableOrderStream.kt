package io.mgfirefox.stream.order.comparable

import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.stream.order.OrderStream

interface ComparableOrderStream<ElementT, out StreamT> : OrderStream<ElementT, StreamT>
// @formatter:off
    where ElementT : Comparable<ElementT>,
          StreamT : ComparableOrderStream<ElementT, StreamT> { // @formatter:on
    fun sortAscending(): StreamT
    fun sortDescending(): StreamT
}