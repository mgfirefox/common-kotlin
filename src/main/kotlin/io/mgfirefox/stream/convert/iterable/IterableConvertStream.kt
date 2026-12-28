package io.mgfirefox.stream.convert.iterable

import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.convert.ConvertStream

interface IterableConvertStream<ElementT, out StreamT> :
    ConvertStream<ReadOnlyIterable<ElementT>, StreamT>
// @formatter:off
    where StreamT : IterableConvertStream<ElementT, StreamT> // @formatter:on