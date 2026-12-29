package io.mgfirefox.stream.filter.element

import io.mgfirefox.stream.filter.FilterStream

interface ElementFilterStream<out ElementT, out StreamT> : FilterStream<ElementT, StreamT>
// @formatter:off
    where StreamT : ElementFilterStream<ElementT, StreamT> // @formatter:on