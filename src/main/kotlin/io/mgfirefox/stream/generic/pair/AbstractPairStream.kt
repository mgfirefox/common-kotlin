package io.mgfirefox.stream.generic.pair

import io.mgfirefox.collection.map.LinkedHashMap
import io.mgfirefox.data.pair.Pair
import io.mgfirefox.stream.KSStream
import io.mgfirefox.stream.generic.AbstractGenericStream

abstract class AbstractPairStream<FirstT, SecondT> protected constructor(
    pairStream: KSStream<Pair<FirstT, SecondT>>
) : AbstractGenericStream<Pair<FirstT, SecondT>, PairStream<FirstT, SecondT>>(pairStream),
    PairStream<FirstT, SecondT> {
    final override fun toLinkedHashMap(): LinkedHashMap<FirstT, SecondT> {
        val linkedHashMap = LinkedHashMap(map { pair -> pair.unwrapPair() }.unwrapStream().toMap())

        return linkedHashMap
    }
}