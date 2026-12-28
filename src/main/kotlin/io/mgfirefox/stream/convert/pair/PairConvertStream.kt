package io.mgfirefox.stream.convert.pair

import io.mgfirefox.collection.map.LinkedHashMap
import io.mgfirefox.data.pair.Pair
import io.mgfirefox.stream.convert.ConvertStream

interface PairConvertStream<FirstT, SecondT, out StreamT> :
    ConvertStream<Pair<FirstT, SecondT>, StreamT>
// @formatter:off
    where StreamT : PairConvertStream<FirstT, SecondT, StreamT> { // @formatter:on
    fun toLinkedHashMap(): LinkedHashMap<FirstT, SecondT>
}