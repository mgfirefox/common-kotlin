package io.mgfirefox.stream.transform.comparable

import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.stream.transform.TransformStream

interface ComparableTransformStream<ElementT, out StreamT> : TransformStream<ElementT, StreamT>
// @formatter:off
    where ElementT : Comparable<ElementT>,
          StreamT : ComparableTransformStream<ElementT, StreamT> // @formatter:on