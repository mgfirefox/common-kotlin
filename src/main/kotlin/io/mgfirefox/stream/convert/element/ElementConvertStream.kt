package io.mgfirefox.stream.convert.element

import io.mgfirefox.stream.convert.ConvertStream

interface ElementConvertStream<ElementT, out StreamT> : ConvertStream<ElementT, StreamT>
// @formatter:off
    where StreamT : ElementConvertStream<ElementT, StreamT> // @formatter:on