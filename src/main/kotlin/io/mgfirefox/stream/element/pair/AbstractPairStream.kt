package io.mgfirefox.stream.element.pair

import io.mgfirefox.collection.map.LinkedHashMap
import io.mgfirefox.data.pair.Pair
import io.mgfirefox.stream.KCStream
import io.mgfirefox.stream.element.AbstractElementStream
import io.mgfirefox.stream.element.JUSElementStream

abstract class AbstractPairStream<FirstT, SecondT, out StreamT> protected constructor(
    pairStream: KCStream<Pair<FirstT, SecondT>>
) : AbstractElementStream<Pair<FirstT, SecondT>, StreamT>(pairStream),
    PairStream<FirstT, SecondT, StreamT>
// @formatter:off
    where StreamT : PairStream<FirstT, SecondT, StreamT> { // @formatter:on
    protected constructor(pairStream: JUSElementStream<Pair<FirstT, SecondT>>) : this(
        pairStream.toList())

    final override fun toLinkedHashMap(): LinkedHashMap<FirstT, SecondT> {
        val linkedHashMap = LinkedHashMap(map { pair -> pair.unwrapPair() }.unwrapStream().toMap())

        return linkedHashMap
    }
}