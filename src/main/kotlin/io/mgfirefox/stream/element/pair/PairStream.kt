package io.mgfirefox.stream.element.pair

import io.mgfirefox.data.pair.Pair
import io.mgfirefox.stream.convert.pair.PairConvertStream
import io.mgfirefox.stream.element.ElementStream
import io.mgfirefox.stream.filter.pair.PairFilterStream
import io.mgfirefox.stream.order.pair.PairOrderStream
import io.mgfirefox.stream.transform.pair.PairTransformStream

interface PairStream<FirstT, SecondT, out StreamT> : ElementStream<Pair<FirstT, SecondT>, StreamT>,
    PairTransformStream<FirstT, SecondT, StreamT>, PairFilterStream<FirstT, SecondT, StreamT>,
    PairOrderStream<FirstT, SecondT, StreamT>, PairConvertStream<FirstT, SecondT, StreamT>
// @formatter:off
    where StreamT : PairStream<FirstT, SecondT, StreamT> // @formatter:on