package io.mgfirefox.stream.filter.pair

import io.mgfirefox.data.pair.Pair
import io.mgfirefox.stream.filter.FilterStream

interface PairFilterStream<out FirstT, out SecondT, out StreamT> :
    FilterStream<Pair<FirstT, SecondT>, StreamT>
// @formatter:off
    where StreamT : PairFilterStream<FirstT, SecondT, StreamT> // @formatter:on