package io.mgfirefox.stream.filter.comparable

import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.stream.filter.FilterStream

interface ComparableFilterStream<ElementT, out StreamT> : FilterStream<ElementT, StreamT>
// @formatter:off
    where ElementT : Comparable<ElementT>,
          StreamT : ComparableFilterStream<ElementT, StreamT> // @formatter:on