package io.mgfirefox.stream.transform.comparable

import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.stream.transform.TransformStream

interface ComparableTransformStream<ComparableT, out StreamT> :
    TransformStream<ComparableT, StreamT>
// @formatter:off
    where ComparableT : Comparable<ComparableT>,
          StreamT : ComparableTransformStream<ComparableT, StreamT> // @formatter:on