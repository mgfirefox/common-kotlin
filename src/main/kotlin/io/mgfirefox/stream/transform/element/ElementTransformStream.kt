package io.mgfirefox.stream.transform.element

import io.mgfirefox.stream.transform.TransformStream

interface ElementTransformStream<out ElementT, out StreamT> : TransformStream<ElementT, StreamT>
// @formatter:off
    where StreamT : ElementTransformStream<ElementT, StreamT> // @formatter:on