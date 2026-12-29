@file:JvmName("ElementStreamUtility")

package io.mgfirefox.stream.generic.element

import io.mgfirefox.data.pair.Pair
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.JUSStream
import io.mgfirefox.stream.KCStream
import io.mgfirefox.stream.convert.ConvertStream
import io.mgfirefox.stream.filter.FilterStream
import io.mgfirefox.stream.generic.GenericStream
import io.mgfirefox.stream.generic.iterable.DefaultIterableStream
import io.mgfirefox.stream.generic.pair.DefaultPairStream
import io.mgfirefox.stream.order.OrderStream
import io.mgfirefox.stream.transform.TransformStream

interface ElementStream<ElementT> : GenericStream<ElementT, ElementStream<ElementT>>,
    TransformStream<ElementT, ElementStream<ElementT>>,
    FilterStream<ElementT, ElementStream<ElementT>>, OrderStream<ElementT, ElementStream<ElementT>>,
    ConvertStream<ElementT, ElementStream<ElementT>>

fun <ElementT, StreamT> StreamT.toStream(): KCStream<ElementT>
// @formatter:off
    where StreamT : JUSElementStream<ElementT> { // @formatter:on
    return toList()
}

fun <ElementT, StreamT> StreamT.toJavaElementStream(): JUSElementStream<ElementT>
// @formatter:off
    where StreamT : KCStream<ElementT> { // @formatter:on
    return toList().stream()
}

fun <ElementT, StreamT> StreamT.wrapDefaultElementStream(): DefaultElementStream<ElementT>
// @formatter:off
    where StreamT : JUSElementStream<ElementT> { // @formatter:on
    return DefaultElementStream(toStream())
}

fun <FirstT, SecondT, StreamT> StreamT.wrapDefaultIterableStream(): DefaultPairStream<FirstT, SecondT>
// @formatter:off
    where StreamT : JUSElementStream<Pair<FirstT, SecondT>> { // @formatter:on
    return DefaultPairStream(toStream())
}

fun <ElementT, StreamT> StreamT.wrapDefaultIterableStream(): DefaultIterableStream<ElementT>
// @formatter:off
    where StreamT : JUSElementStream<ReadOnlyIterable<ElementT>> { // @formatter:on
    return DefaultIterableStream(toStream())
}

fun <ElementT, StreamT> StreamT.unwrapJavaStream(): JUSStream<ElementT, *>
// @formatter:off
    where StreamT : ElementStream<ElementT> { // @formatter:on
    return unwrapJavaElementStream()
}

fun <ElementT, StreamT> StreamT.unwrapJavaElementStream(): JUSElementStream<ElementT>
// @formatter:off
    where StreamT : ElementStream<ElementT> { // @formatter:on
    return unwrapStream().toJavaElementStream()
}