package io.mgfirefox.stream.order.element

import io.mgfirefox.stream.order.OrderStream

interface ElementOrderStream<out ElementT, out StreamT> : OrderStream<ElementT, StreamT>
// @formatter:off
    where StreamT : ElementOrderStream<ElementT, StreamT> // @formatter:on