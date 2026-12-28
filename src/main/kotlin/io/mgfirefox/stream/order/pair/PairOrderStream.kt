package io.mgfirefox.stream.order.pair

import io.mgfirefox.data.pair.Pair
import io.mgfirefox.stream.order.OrderStream

interface PairOrderStream<out FirstT, out SecondT, out StreamT> :
    OrderStream<Pair<FirstT, SecondT>, StreamT>
// @formatter:off
    where StreamT : PairOrderStream<FirstT, SecondT, StreamT> // @formatter:on