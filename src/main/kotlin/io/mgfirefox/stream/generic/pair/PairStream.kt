package io.mgfirefox.stream.generic.pair

import io.mgfirefox.data.pair.Pair
import io.mgfirefox.stream.convert.pair.PairConvertStream
import io.mgfirefox.stream.filter.pair.PairFilterStream
import io.mgfirefox.stream.generic.GenericStream
import io.mgfirefox.stream.order.pair.PairOrderStream
import io.mgfirefox.stream.transform.pair.PairTransformStream

interface PairStream<FirstT, SecondT> :
    GenericStream<Pair<FirstT, SecondT>, PairStream<FirstT, SecondT>>,
    PairTransformStream<FirstT, SecondT, PairStream<FirstT, SecondT>>,
    PairFilterStream<FirstT, SecondT, PairStream<FirstT, SecondT>>,
    PairOrderStream<FirstT, SecondT, PairStream<FirstT, SecondT>>,
    PairConvertStream<FirstT, SecondT, PairStream<FirstT, SecondT>>