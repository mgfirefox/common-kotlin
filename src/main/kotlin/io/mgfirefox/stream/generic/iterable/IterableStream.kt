package io.mgfirefox.stream.generic.iterable

import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.convert.iterable.IterableConvertStream
import io.mgfirefox.stream.filter.iterable.IterableFilterStream
import io.mgfirefox.stream.generic.GenericStream
import io.mgfirefox.stream.order.iterable.IterableOrderStream
import io.mgfirefox.stream.transform.iterable.IterableTransformStream

interface IterableStream<ElementT> :
    GenericStream<ReadOnlyIterable<ElementT>, IterableStream<ElementT>>,
    IterableTransformStream<ElementT, IterableStream<ElementT>>,
    IterableFilterStream<ElementT, IterableStream<ElementT>>,
    IterableOrderStream<ElementT, IterableStream<ElementT>>,
    IterableConvertStream<ElementT, IterableStream<ElementT>>