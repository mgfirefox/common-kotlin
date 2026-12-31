package io.mgfirefox.stream.order.comparable

import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.stream.order.OrderStream

interface ComparableOrderStream<ComparableT, out StreamT> : OrderStream<ComparableT, StreamT>
// @formatter:off
    where ComparableT : Comparable<ComparableT>,
          StreamT : ComparableOrderStream<ComparableT, StreamT> { // @formatter:on
    fun sortAscending(): StreamT
    fun sortDescending(): StreamT
}