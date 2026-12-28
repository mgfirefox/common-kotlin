package io.mgfirefox.stream.transform.pair

import io.mgfirefox.data.pair.Pair
import io.mgfirefox.stream.transform.TransformStream

interface PairTransformStream<out FirstT, out SecondT, out StreamT> :
    TransformStream<Pair<FirstT, SecondT>, StreamT>
// @formatter:off
    where StreamT : PairTransformStream<FirstT, SecondT, StreamT> // @formatter:on