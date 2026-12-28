package io.mgfirefox.stream.order

import io.mgfirefox.stream.Stream

interface OrderStream<out ElementT, out StreamT> : Stream<ElementT, StreamT>
// @formatter:off
    where StreamT : OrderStream<ElementT, StreamT> { // @formatter:on
    fun reverse(): StreamT

    fun shuffle(): StreamT
}