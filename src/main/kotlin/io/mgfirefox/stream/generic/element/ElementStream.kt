@file:JvmName("ElementStreamUtility")

package io.mgfirefox.stream.generic.element

import io.mgfirefox.data.pair.Pair
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.JUSStream
import io.mgfirefox.stream.KSStream
import io.mgfirefox.stream.convert.element.ElementConvertStream
import io.mgfirefox.stream.filter.element.ElementFilterStream
import io.mgfirefox.stream.generic.GenericStream
import io.mgfirefox.stream.generic.comparable.DefaultComparableStream
import io.mgfirefox.stream.generic.iterable.DefaultIterableStream
import io.mgfirefox.stream.generic.pair.DefaultPairStream
import io.mgfirefox.stream.order.element.ElementOrderStream
import io.mgfirefox.stream.transform.element.ElementTransformStream
import kotlin.streams.asSequence
import kotlin.streams.asStream

interface ElementStream<ElementT> : GenericStream<ElementT, ElementStream<ElementT>>,
    ElementTransformStream<ElementT, ElementStream<ElementT>>,
    ElementFilterStream<ElementT, ElementStream<ElementT>>,
    ElementOrderStream<ElementT, ElementStream<ElementT>>,
    ElementConvertStream<ElementT, ElementStream<ElementT>>

fun <ElementT, StreamT> wrapDefaultElementStream(
    elementStream: StreamT
): DefaultElementStream<ElementT>
// @formatter:off
    where StreamT : JUSElementStream<ElementT> { // @formatter:on
    return DefaultElementStream(elementStream.toStream())
}

fun <FirstT, SecondT, StreamT> wrapDefaultPairStream(
    pairStream: StreamT
): DefaultPairStream<FirstT, SecondT>
// @formatter:off
    where StreamT : JUSElementStream<Pair<FirstT, SecondT>> { // @formatter:on
    return DefaultPairStream(pairStream.toStream())
}

fun <ElementT, StreamT> wrapDefaultIterableStream(
    iterableStream: StreamT
): DefaultIterableStream<ElementT>
// @formatter:off
    where StreamT : JUSElementStream<ReadOnlyIterable<ElementT>> { // @formatter:on
    return DefaultIterableStream(iterableStream.toStream())
}

fun <ElementT, StreamT> wrapDefaultComparableStream(
    comparableStream: StreamT
): DefaultComparableStream<ElementT>
// @formatter:off
    where ElementT : Comparable<ElementT>,
          StreamT : JUSElementStream<ElementT> { // @formatter:on
    return DefaultComparableStream(comparableStream.toStream())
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

private fun <ElementT, StreamT> StreamT.toStream(): KSStream<ElementT>
// @formatter:off
        where StreamT : JUSElementStream<ElementT> { // @formatter:on
    return asSequence()
}

private fun <ElementT, StreamT> StreamT.toJavaElementStream(): JUSElementStream<ElementT>
// @formatter:off
        where StreamT : KSStream<ElementT> { // @formatter:on
    return asStream()
}